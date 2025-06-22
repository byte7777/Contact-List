package de.fhms.sweng.contactlist.inbound.controller.friendList;

import com.fasterxml.jackson.databind.ObjectMapper;

import de.fhms.sweng.contactlist.inbound.dto.FriendRequestDTO;
import de.fhms.sweng.contactlist.inbound.dto.LoginDTO;
import de.fhms.sweng.contactlist.inbound.dto.RegisterDTO;
import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.FriendList;
import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.model.Exception.AlreadyInFriendListException;
import de.fhms.sweng.contactlist.model.Services.FriendListService.ManageFriendListService;
import de.fhms.sweng.contactlist.outbound.FriendListRepository;
import de.fhms.sweng.contactlist.outbound.FriendRequestRepository;
import de.fhms.sweng.contactlist.outbound.UserRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.WebApplicationContext;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@Transactional
class FriendListManageControllerIntegrationTest {

    @Autowired
    private WebApplicationContext context;
    @Autowired
    private ObjectMapper objectMapper;
    @Autowired
    private FriendRequestRepository friendRequestRepo;
    @Autowired
    private FriendListRepository friendListRepository;
    @Autowired
    private UserRepository userRepository;

    private MockMvc mockMvc;
    private String aliceJwt;
    private String annaJwt;
    private UserDTO annaUserDTO;

    @BeforeEach
    void setUp() throws Exception {
        friendRequestRepo.deleteAll();
        friendListRepository.deleteAll();
        userRepository.deleteAll();

        mockMvc = MockMvcBuilders.webAppContextSetup(context).build();

        // Alice registrieren
        RegisterDTO alice = new RegisterDTO();
        alice.setFirstname("Alice");
        alice.setLastname("Sender");
        alice.setEmail("alice@example.com");
        alice.setPassword("password");
        alice.setAge(30);
        alice.setNotes("sender test");

        mockMvc.perform(post("/rest/users/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(alice)))
            .andExpect(status().isOk());

        // Alice einloggen (wie gehabt)
        LoginDTO loginAlice = new LoginDTO();
        loginAlice.setEmail("alice@example.com");
        loginAlice.setPassword("password");

        MvcResult aliceLoginResult = mockMvc.perform(post("/rest/users/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(loginAlice)))
            .andExpect(status().isOk())
            .andReturn();

        aliceJwt = aliceLoginResult.getResponse().getContentAsString();

        // Anna einloggen (ist schon in der Datenbank, laut data.sql)
        LoginDTO loginAnna = new LoginDTO();
        loginAnna.setEmail("anna@example.com");
        loginAnna.setPassword("pass123");

        MvcResult annaLoginResult = mockMvc.perform(post("/rest/users/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(loginAnna)))
            .andExpect(status().isOk())
            .andReturn();

        annaJwt = annaLoginResult.getResponse().getContentAsString();

        // Anna-User laden für UserDTO (z. B. für Add/Remove)
        User anna = userRepository.findByEmail("anna@example.com");
        annaUserDTO = new UserDTO();
        annaUserDTO.setId(anna.getId());
        annaUserDTO.setEmail(anna.getEmail());
    }

    @Test
    @Disabled
    void aliceAddsAndRemovesAnnaAsFriend() throws Exception {
        // Alice fügt Anna als Freund hinzu
        mockMvc.perform(put("/rest/friendList/add-Friend/")
                .header("Authorization", "Bearer " + annaJwt)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(annaUserDTO)))
            .andExpect(status().isOk());
            //.andExpect(jsonPath("$.friends[0].email").value("anna@example.com"));

        // Alice entfernt Anna wieder als Freund
        mockMvc.perform(delete("/rest/friendList/remove-Friend/")
                .header("Authorization", "Bearer " + annaJwt)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(annaUserDTO)))
            .andExpect(status().isOk());
    }
}




