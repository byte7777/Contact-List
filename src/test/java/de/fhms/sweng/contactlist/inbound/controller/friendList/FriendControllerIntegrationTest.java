package de.fhms.sweng.contactlist.inbound.controller.friendList;

import com.fasterxml.jackson.databind.ObjectMapper;
import de.fhms.sweng.contactlist.inbound.dto.LoginDTO;
import de.fhms.sweng.contactlist.inbound.dto.RegisterDTO;
import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.outbound.FriendListRepository;
import de.fhms.sweng.contactlist.outbound.FriendRequestRepository;
import de.fhms.sweng.contactlist.outbound.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

 @Disabled //TODO FIX TEST !!
@SpringBootTest
@AutoConfigureMockMvc
public class FriendControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private FriendRequestRepository friendRequestRepo;

    @Autowired
    private FriendListRepository friendListRepository;

    @Autowired
    private UserRepository userRepository;

    private String userJwt;

    @BeforeEach
    void setUp() throws Exception {
        friendRequestRepo.deleteAll();
        friendListRepository.deleteAll();
        userRepository.deleteAll();

        // ========== Sender registrieren ==========
        RegisterDTO sender = new RegisterDTO();
        sender.setFirstname("Alice");
        sender.setLastname("Sender");
        sender.setEmail("alice@example.com");
        sender.setPassword("password");
        sender.setNumber("491701111111");
        sender.setBirthday("01.01.1995");
        sender.setAge(30);
        sender.setNotes("sender test");

        mockMvc.perform(post("/rest/users/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(sender)))
            .andExpect(status().isOk());

        // ========== Empfänger registrieren ==========
        RegisterDTO receiver = new RegisterDTO();
        receiver.setFirstname("Bob");
        receiver.setLastname("Receiver");
        receiver.setEmail("bob@example.com");
        receiver.setPassword("password");
        receiver.setNumber("491702222222");
        receiver.setBirthday("01.01.1996");
        receiver.setAge(29);
        receiver.setNotes("receiver test");

        mockMvc.perform(post("/rest/users/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(receiver)))
            .andExpect(status().isOk());

        // ========== Login für Sender ==========
        LoginDTO loginSender = new LoginDTO();
        loginSender.setEmail("alice@example.com");
        loginSender.setPassword("password");

        MvcResult loginResult = mockMvc.perform(post("/rest/users/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(loginSender)))
            .andExpect(status().isOk())
            .andReturn();

        userJwt = loginResult.getResponse().getContentAsString(); // enthält: Bearer eyJhbGciOi...

        // ========== Bob nach Registrierung laden ==========
        User bob = userRepository.findByEmail("bob@example.com");
           // .orElseThrow(() -> new IllegalStateException("Bob wurde nicht gespeichert"));

        // ========== UserDTO erstellen ==========
        UserDTO friend = new UserDTO();
        friend.setId(bob.getId());
        friend.setEmail(bob.getEmail());

    }

    @Test
    void testAddFriendToFriendList() throws Exception {
        // ========== Bob als Freund hinzufügen ==========
        UserDTO friend = new UserDTO();
        friend.setEmail("bob@example.com"); // Wichtig: muss zur registrierten Userin passen

        mockMvc.perform(put("/rest/friendList/add-Friend/")
                .header("Authorization", userJwt)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(friend)))
            .andExpect(status().isOk());
    }

    @Test
    void testRemoveFriendFromFriendList() throws Exception {
        // ========== Bob entfernen ==========
        UserDTO friend = new UserDTO();
        friend.setEmail("bob@example.com");

        mockMvc.perform(delete("/rest/friendList/remove-Friend/")
                .header("Authorization", userJwt)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(friend)))
            .andExpect(status().isOk());
    }
}

