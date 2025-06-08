package de.fhms.sweng.contactlist.inbound.controller.event;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;


import de.fhms.sweng.contactlist.inbound.dto.AddressDTO;
import de.fhms.sweng.contactlist.inbound.dto.LoginDTO;
import de.fhms.sweng.contactlist.inbound.dto.RegisterDTO;

import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.model.EventPublisher.EventType;
import de.fhms.sweng.contactlist.model.EventPublisher.DeadLetterQueue.DeadLetterEvent;
import de.fhms.sweng.contactlist.model.EventPublisher.DeadLetterQueue.DeadLetterService;
import de.fhms.sweng.contactlist.outbound.UserRepository;
import de.fhms.sweng.contactlist.outbound.Event.DeadLetterQueue.DeadLetterRepository;

import com.fasterxml.jackson.databind.ObjectMapper;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;



@AutoConfigureMockMvc
@SpringBootTest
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

    @Mock
    private DeadLetterService deadLetterService;

    private String jwt;

    private int userId;

    private int eventid;

    @BeforeEach
    void setup() throws Exception {
        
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

    this.jwt = adminResult.getResponse().getContentAsString(); // JWT für weitere Tests speichern

    User registeredUser = userRepository.findByEmail("testuser@example.com");
    this.userId = registeredUser.getId();
    
    //create test obj
    DeadLetterEvent deadletter = new DeadLetterEvent();
    deadletter.setAggregateId(1);
    deadletter.setErrorMessage("test message");
    deadletter.setEventType(EventType.USER_CREATED);
    deadletter.setFailedAt(null);
    deadletter.setResolved(false);

    deadLetterEventRepository.save(deadletter);

    DeadLetterEvent saved = deadLetterEventRepository.save(deadletter);
    this.eventid = saved.getId(); 
    }

    @Test
    void listDeadEvents_returnsUnresolvedEvents() throws Exception {
        mockMvc.perform(get("/rest/dead-events/get")
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + this.jwt))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].resolved").value(false));
    }

    /*@Test
    void resendEvent_successful() throws Exception {

       // doNothing().when(deadLetterService).resendEvent(eventid);

        mockMvc.perform(post("/rest/dead-events/resend/" + eventid)
                    .header(HttpHeaders.AUTHORIZATION, "Bearer " + this.jwt))
                .andExpect(status().isOk())
                .andExpect(content().string("Resend was successfully"));

        verify(deadLetterService).resendEvent(eventid);
    }*/ //TODO !! ??

    @Test
    void resendEvent_failure() throws Exception {

        doThrow(new RuntimeException("Retry failed: Queue unreachable"))
                .when(deadLetterService).resendEvent(eventid);

        mockMvc.perform(post("/rest/dead-events/resend/" + eventid)
                    .header(HttpHeaders.AUTHORIZATION, "Bearer " + this.jwt))
                .andExpect(status().is5xxServerError());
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
