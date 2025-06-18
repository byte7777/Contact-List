package de.fhms.sweng.contactlist.inbound.controller.event;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.fasterxml.jackson.databind.ObjectMapper;
import de.fhms.sweng.contactlist.inbound.dto.AddressDTO;
import de.fhms.sweng.contactlist.inbound.dto.LoginDTO;
import de.fhms.sweng.contactlist.inbound.dto.RegisterDTO;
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

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class DeadLetterEventControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private DeadLetterRepository deadLetterEventRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private DeadLetterService deadLetterService;

    @MockBean
    private RabbitTemplate rabbitTemplate; // <-- Mocked über Spring-Kontext

    private String jwt;
    private int userId;
    private int eventid;

    @BeforeEach
    void setup() throws Exception {
        userRepository.deleteAll();

        RegisterDTO user = new RegisterDTO();
        user.setFirstname("John");
        user.setLastname("Doe");
        user.setEmail("testuser@example.com");
        user.setPassword("passwort123");
        user.setNumber("491701234567");
        user.setBirthday("01.01.1990");
        user.setAge(30);
        user.setNotes("delete test");

        AddressDTO address = new AddressDTO();
        address.setId(1)
               .setStreet("Musterstraße 1")
               .setCity("Musterstadt")
               .setState("NRW")
               .setZipCode("12345")
               .setCountry("Deutschland");
        user.setAddressDTO(address);

        mockMvc.perform(post("/rest/users/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(user)))
            .andExpect(status().isOk());

        LoginDTO loginDTO = new LoginDTO();
        loginDTO.setEmail("testuser@example.com");
        loginDTO.setPassword("passwort123");

        MvcResult loginResult = mockMvc.perform(post("/rest/users/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(loginDTO)))
            .andExpect(status().isOk())
            .andReturn();

        String userJwt = loginResult.getResponse().getContentAsString();

        MvcResult adminResult = mockMvc.perform(put("/rest/users/newAdmin")
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + userJwt))
            .andExpect(status().isOk())
            .andReturn();

        this.jwt = adminResult.getResponse().getContentAsString();
        this.userId = userRepository.findByEmail("testuser@example.com").getId();

        DeadLetterEvent deadletter = new DeadLetterEvent();
        deadletter.setAggregateId(1);
        deadletter.setErrorMessage("test message");
        deadletter.setEventType(EventType.USER_CREATED);
        deadletter.setPayload("some payload");
        deadletter.setFailedAt(null);
        deadletter.setResolved(false);

        DeadLetterEvent saved = deadLetterEventRepository.save(deadletter);
        this.eventid = saved.getId();
    }

    @Test
    void resendEvent_successful() throws Exception {
        // Arrange
        doNothing().when(rabbitTemplate).convertAndSend(anyString(), anyString(), any(String.class));

        // Act
        mockMvc.perform(post("/rest/dead-events/resend/" + eventid)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + this.jwt))
            .andExpect(status().isOk());

        // Assert
        DeadLetterEvent updated = deadLetterEventRepository.findById(eventid).orElseThrow();
        assertTrue(updated.isResolved());

        verify(rabbitTemplate).convertAndSend(
                eq("usermanger.events.exchange"),
                eq(updated.getEventType().toString()),
                eq(updated.getPayload())
        );
    }

    @Test
    void resendEvent_failure() throws Exception {
        // Arrange
        doThrow(new AmqpException("Connection error"))
                .when(rabbitTemplate).convertAndSend(anyString(), anyString(), any(String.class));

        // Act + Assert
        mockMvc.perform(post("/rest/dead-events/resend/" + eventid)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + this.jwt))
            .andExpect(status().is5xxServerError());

        DeadLetterEvent notUpdated = deadLetterEventRepository.findById(eventid).orElseThrow();
        assertFalse(notUpdated.isResolved());
    }

    @Test
    void deleteEvent_works() throws Exception {
        mockMvc.perform(delete("/rest/dead-events/delete/" + eventid)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + this.jwt))
            .andExpect(status().isOk())
            .andExpect(content().string("Dead Letter was delete"));

        assertTrue(deadLetterEventRepository.findById(eventid).isEmpty());
    }
}
