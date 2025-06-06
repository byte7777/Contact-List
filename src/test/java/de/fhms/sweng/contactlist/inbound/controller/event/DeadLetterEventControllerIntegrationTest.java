package de.fhms.sweng.contactlist.inbound.controller.event;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import de.fhms.sweng.contactlist.inbound.dto.AddressDTO;
import de.fhms.sweng.contactlist.inbound.dto.LoginDTO;
import de.fhms.sweng.contactlist.inbound.dto.RegisterDTO;
import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.Role;
import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.model.EventPublisher.EventType;
import de.fhms.sweng.contactlist.model.EventPublisher.DeadLetterQueue.DeadLetterEvent;
import de.fhms.sweng.contactlist.model.EventPublisher.DeadLetterQueue.DeadLetterService;
import de.fhms.sweng.contactlist.model.Exception.NotFoundException;
import de.fhms.sweng.contactlist.outbound.UserRepository;
import de.fhms.sweng.contactlist.outbound.Event.DeadLetterQueue.DeadLetterRepository;
import jakarta.transaction.Transactional;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertFalse;

@SpringBootTest
@AutoConfigureMockMvc
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@Transactional
public class DeadLetterEventControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private DeadLetterService deadLetterService;

    @Autowired
    private DeadLetterRepository deadLetterEventRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ObjectMapper objectMapper;

    private UUID eventId;

    private String token;


    @BeforeEach
    void setUp() throws JsonProcessingException, Exception {
        // 0. Alles löschen
    userRepository.deleteAll();

    // 1. Benutzer anlegen (als User)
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

    // 2. Als normaler User einloggen, JWT holen
    LoginDTO loginDTO = new LoginDTO();
    loginDTO.setEmail("testuser@example.com");
    loginDTO.setPassword("passwort123");

    MvcResult loginResult = mockMvc.perform(post("/rest/users/login")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(loginDTO)))
        .andExpect(status().isOk())
        .andReturn();

    String userJwt = loginResult.getResponse().getContentAsString();

    // 3. Endpunkt /newAdmin aufrufen, um neuen Admin-JWT zu bekommen
    MvcResult adminResult = mockMvc.perform(put("/rest/users/newAdmin")
            .header(HttpHeaders.AUTHORIZATION, "Bearer " + userJwt))
        .andExpect(status().isOk())
        .andReturn();

        this.token = adminResult.getResponse().getContentAsString(); // JWT für weitere Tests speichern

        // Beispiel-Event anlegen
        DeadLetterEvent event = new DeadLetterEvent();
        event.setResolved(false);
        event.setEventType(EventType.USER_UPDATED);
        event = deadLetterEventRepository.save(event);
    }

    @Test
    @WithMockUser(username = "mockAdmin", roles = {"ADMIN"}) // -> ergibt ROLE_ADMIN
    void listDeadEvents_returnsUnresolvedEvents() throws Exception {

        mockMvc.perform(get("/rest/dead-events/get"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].resolved").value(false));
    }



    @Test
    @WithMockUser(authorities = {"ROLE_ADMIN"})
    void resendEvent_works() throws Exception {
        mockMvc.perform(post("/" + eventId + "/api/dead-events/resend"))
            .andExpect(status().isOk())
            .andExpect(content().string("Resend was successfully"));
        // Optional: Hier könntest du noch prüfen, dass das Event z.B. als "resent" markiert ist o.ä.
    }

    @Test
    @WithMockUser(authorities = {"ROLE_ADMIN"})
    void deleteEvent_works() throws Exception {
        mockMvc.perform(delete("/api/dead-events/delete/" + eventId))
            .andExpect(status().isOk())
            .andExpect(content().string("Dead Letter was delete"));
        assertFalse(deadLetterEventRepository.findById(eventId).isPresent());
    }
}
