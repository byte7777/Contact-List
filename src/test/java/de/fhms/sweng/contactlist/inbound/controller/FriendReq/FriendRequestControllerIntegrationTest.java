package de.fhms.sweng.contactlist.inbound.controller.FriendReq;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;

import de.fhms.sweng.contactlist.inbound.dto.FriendRequestDTO;
import de.fhms.sweng.contactlist.inbound.dto.LoginDTO;
import de.fhms.sweng.contactlist.inbound.dto.RegisterDTO;
import de.fhms.sweng.contactlist.model.Services.FriendRequestService.FriendRequestService;
import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.outbound.FriendListRepository;
import de.fhms.sweng.contactlist.outbound.FriendRequestRepository;
import de.fhms.sweng.contactlist.outbound.UserRepository;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Disabled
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

    @Autowired
    private FriendListRepository friendListRepository;

    private User senderUser;
    private User receiverUser;
    private String userJwt;

    @BeforeEach
    void setUp() throws Exception {
    friendRequestRepo.deleteAll();
    friendListRepository.deleteAll();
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
    System.out.println("Sender ID: " + senderUser.getId());
    System.out.println("Receiver ID: " + receiverUser.getId());
    System.out.println("JWT: " + userJwt);

}


    @Test
    void sendFriendRequest_shouldCreateRequest() throws Exception {
        mockMvc.perform(put("/rest/friendRequest/add/{senderID}/{receiverID}", senderUser.getId(), receiverUser.getId())
        .header("Authorization", "Bearer " + userJwt)
        .contentType(MediaType.APPLICATION_JSON))
    .andExpect(status().isOk())
    .andExpect(jsonPath("$.senderId").value(senderUser.getId()))
    .andExpect(jsonPath("$.receiverId").value(receiverUser.getId()));
    }


    @Test
    void cancelFriendRequest_shouldWork() throws Exception {
      // Zuerst Anfrage senden
      FriendRequestDTO friendRequestDTO = friendRequestService.sendFriendRequest(senderUser.getId(), receiverUser.getId());

        mockMvc.perform(put("/rest/friendRequest/cancel")
                    .header(HttpHeaders.AUTHORIZATION, "Bearer " + userJwt)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(friendRequestDTO)))
                .andExpect(status().isOk());
    }

  @Test 
    void acceptFriendRequest_shouldWork() throws Exception {
        //zuerst Anfrage senden
        FriendRequestDTO friendRequestDTO = friendRequestService.sendFriendRequest(senderUser.getId(), receiverUser.getId());

        mockMvc.perform(put("/rest/friendRequest/accept")
                    .header(HttpHeaders.AUTHORIZATION, "Bearer " + userJwt)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(friendRequestDTO)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.friendRequestStatus").value("ACCEPTED"));
    }

}
