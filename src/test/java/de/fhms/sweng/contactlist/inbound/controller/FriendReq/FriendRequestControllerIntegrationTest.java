package de.fhms.sweng.contactlist.inbound.controller.FriendReq;


import com.fasterxml.jackson.databind.ObjectMapper;

import de.fhms.sweng.contactlist.inbound.dto.FriendRequestDTO;
import de.fhms.sweng.contactlist.inbound.dto.LoginDTO;
import de.fhms.sweng.contactlist.inbound.dto.RegisterDTO;
import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.FriendRequest;
import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.model.Services.FriendRequestService.FriendRequestService;
import de.fhms.sweng.contactlist.outbound.FriendRequestRepository;
import de.fhms.sweng.contactlist.outbound.UserRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class FriendRequestControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private FriendRequestService friendRequestService;

    @Autowired
    private FriendRequestRepository friendRequestRepo;

    private User senderUser;
    private User receiverUser;
    private String userJwt;

    @BeforeEach
    void setUp() throws Exception {
    userRepository.deleteAll();

    // Sender registrieren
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

    // Empfänger registrieren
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

    // JWT des Senders holen
    LoginDTO loginSender = new LoginDTO();
    loginSender.setEmail("alice@example.com");
    loginSender.setPassword("password");

    MvcResult loginResult = mockMvc.perform(post("/rest/users/login")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(loginSender)))
        .andExpect(status().isOk())
        .andReturn();

    userJwt = loginResult.getResponse().getContentAsString();

    // Benutzer aus DB holen (für IDs)
    senderUser = userRepository.findByEmail("alice@example.com");
    receiverUser = userRepository.findByEmail("bob@example.com");
}


    @Test
    void sendFriendRequest_shouldCreateRequest() throws Exception {
        mockMvc.perform(put("/rest/friendRequest/add/{senderID}/{receiverID}", senderUser.getId(), receiverUser.getId())
                .header("Authorization", "Bearer " + userJwt)
                .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.sender.id").value(senderUser.getId()))
            .andExpect(jsonPath("$.receiver.id").value(receiverUser.getId()));
    }


    @Test
    void cancelFriendRequest_shouldWork() throws Exception {
        FriendRequestDTO friendRequestDTO = new FriendRequestDTO();
        friendRequestDTO.setReceiverId(receiverUser.getId());
        friendRequestDTO.setSenderId(senderUser.getId());

        // Zuerst Anfrage senden
        friendRequestService.sendFriendRequest(senderUser.getId(), receiverUser.getId());

        mockMvc.perform(put("/friendrequest/cancel")
                    .header(HttpHeaders.AUTHORIZATION, "Bearer " + userJwt)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(friendRequestDTO)))
                .andExpect(status().isOk());
        // Ggf. im Repo prüfen, ob gelöscht etc.
    }

    @Test
    void acceptFriendRequest_shouldWork() throws Exception {
        FriendRequestDTO friendRequestDTO = friendRequestService.sendFriendRequest(senderUser.getId(), receiverUser.getId());

        mockMvc.perform(put("/friendrequest/accept")
                    .header(HttpHeaders.AUTHORIZATION, "Bearer " + userJwt)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(friendRequestDTO)))
                .andExpect(status().isOk());
    }

  /*   private FriendRequestDTO sendFriendRequest() throws Exception {
        UserDTO senderDTO = new UserDTO(senderUser.getId(), senderUser.getFirstname(), null);
        UserDTO receiverDTO = new UserDTO(receiverUser.getId(), receiverUser.getFirstname(), null);

        var requestBody = new Object() {
            public UserDTO sender = senderDTO;
            public UserDTO receiver = receiverDTO;
        };

        var mvcResult = mockMvc.perform(put("/friendrequest/add")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestBody)))
                .andExpect(status().isOk())
                .andReturn();

        String json = mvcResult.getResponse().getContentAsString();
        return objectMapper.readValue(json, FriendRequestDTO.class);
    } */ //TODO
}
