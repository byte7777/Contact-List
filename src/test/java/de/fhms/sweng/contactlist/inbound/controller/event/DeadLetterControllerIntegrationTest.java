package de.fhms.sweng.contactlist.inbound.controller.event;

import com.fasterxml.jackson.databind.ObjectMapper;
import de.fhms.sweng.contactlist.model.EventPublisher.DeadLetterQueue.DeadLetterEvent;
import de.fhms.sweng.contactlist.model.EventPublisher.DeadLetterQueue.DeadLetterService;
import de.fhms.sweng.contactlist.model.EventPublisher.EventType;
import de.fhms.sweng.contactlist.outbound.Event.DeadLetterQueue.DeadLetterRepository;
import de.fhms.sweng.contactlist.outbound.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.springframework.amqp.AmqpException;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class DeadLetterControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private DeadLetterRepository deadLetterRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private DeadLetterService deadLetterService;

    // Einziger Mock: RabbitMQ, weil kein echter Broker läuft!
    @MockBean
    private RabbitTemplate rabbitTemplate;

    private String jwt;
    private int userId;
    private int eventId;

    @BeforeEach
    void setup() throws Exception {
        // Nutzer, Admin & Event vorbereiten – alles "echt"
        userRepository.deleteAll();
        deadLetterRepository.deleteAll();

        // Registrieren
        var user = new de.fhms.sweng.contactlist.inbound.dto.RegisterDTO();
        user.setFirstname("Dead");
        user.setLastname("Admin");
        user.setEmail("deadadmin@example.com");
        user.setPassword("superSecret");
        user.setNumber("491701234500");
        user.setBirthday("01.01.2000");
        user.setAge(24);
        user.setNotes("IntegrationTest");

        mockMvc.perform(post("/rest/users/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(user)))
            .andExpect(status().isOk());

        var loginDTO = new de.fhms.sweng.contactlist.inbound.dto.LoginDTO();
        loginDTO.setEmail("deadadmin@example.com");
        loginDTO.setPassword("superSecret");

        var loginResult = mockMvc.perform(post("/rest/users/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(loginDTO)))
            .andExpect(status().isOk())
            .andReturn();

        String userJwt = loginResult.getResponse().getContentAsString();

        var adminResult = mockMvc.perform(put("/rest/users/newAdmin")
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + userJwt))
            .andExpect(status().isOk())
            .andReturn();

        this.jwt = adminResult.getResponse().getContentAsString();
        this.userId = userRepository.findByEmail("deadadmin@example.com").getId();

        // Dead Letter Event anlegen
        DeadLetterEvent event = new DeadLetterEvent();
        event.setAggregateId(99);
        event.setErrorMessage("integration test");
        event.setEventType(EventType.USER_CREATED);
        event.setPayload("{ \"data\": \"deadlettertest\" }");
        event.setResolved(false);
        event.setFailedAt(null);

        DeadLetterEvent saved = deadLetterRepository.save(event);
        this.eventId = saved.getId();
    }

    @Test
    void listDeadEvents_shouldReturnAllUnresolved() throws Exception {
        mockMvc.perform(get("/rest/dead-events/get")
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + jwt))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].id").value(eventId))
            .andExpect(jsonPath("$[0].resolved").value(false));
    }

    @Test
    void resendDeadEvent_successful() throws Exception {
        // Arrange
        doNothing().when(rabbitTemplate).convertAndSend(anyString(), anyString(), any(String.class));

        // Act
        mockMvc.perform(post("/rest/dead-events/resend/" + eventId)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + jwt))
            .andExpect(status().isOk())
            .andExpect(content().string("Resend was successfully"));

        // Assert
        var updated = deadLetterRepository.findById(eventId).orElseThrow();
        assertTrue(updated.isResolved());

        verify(rabbitTemplate).convertAndSend(
                eq("usermanger.events.exchange"),
                eq(updated.getEventType().toString()),
                eq(updated.getPayload())
        );
    }

    @Test
    void resendDeadEvent_failure_shouldNotSetResolved() throws Exception {
        // Arrange
        doThrow(new AmqpException("RabbitMQ not reachable"))
                .when(rabbitTemplate).convertAndSend(anyString(), anyString(), any(String.class));

        // Act
        mockMvc.perform(post("/rest/dead-events/resend/" + eventId)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + jwt))
            .andExpect(status().is5xxServerError());

        var updated = deadLetterRepository.findById(eventId).orElseThrow();
        assertFalse(updated.isResolved());
    }

    @Test
    void deleteDeadEvent_shouldDeleteFromDb() throws Exception {
        mockMvc.perform(delete("/rest/dead-events/delete/" + eventId)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + jwt))
            .andExpect(status().isOk())
            .andExpect(content().string("Dead Letter was delete"));

        assertTrue(deadLetterRepository.findById(eventId).isEmpty());
    }
}
