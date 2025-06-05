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
import de.fhms.sweng.contactlist.model.EventPublisher.DeadLetterQueue.DeadLetterEvent;
import de.fhms.sweng.contactlist.model.EventPublisher.DeadLetterQueue.DeadLetterService;
import de.fhms.sweng.contactlist.model.Exception.NotFoundException;
import de.fhms.sweng.contactlist.outbound.UserRepository;
import de.fhms.sweng.contactlist.outbound.Event.DeadLetterQueue.DeadLetterRepository;
import jakarta.transaction.Transactional;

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

    private UUID eventId;

    @BeforeEach
    void setUp() {
        // Optional: Einen Admin-User anlegen, falls nötig für Auth
        // User admin = new User("admin", "password", ...);
        // admin.addRole("ROLE_ADMIN");
        // userRepository.save(admin);

        // Beispiel-Event anlegen
        DeadLetterEvent event = new DeadLetterEvent();
        event.setResolved(false);
        event = deadLetterEventRepository.save(event);
    }

    @Test
    @WithMockUser(authorities = {"ROLE_ADMIN"})
    void listDeadEvents_returnsUnresolvedEvents() throws Exception {
        mockMvc.perform(get("/api/dead-events/get"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].message").value("Test event"))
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
