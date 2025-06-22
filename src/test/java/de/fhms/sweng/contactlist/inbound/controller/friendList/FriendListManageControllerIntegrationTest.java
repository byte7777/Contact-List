package de.fhms.sweng.contactlist.inbound.controller.friendList;

import com.fasterxml.jackson.databind.ObjectMapper;
import de.fhms.sweng.contactlist.inbound.dto.LoginDTO;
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
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc(addFilters = true) // ⬅ wichtig für SecurityFilterChain!
@Transactional
@Disabled
class FriendListManageControllerIntegrationTest {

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

    private String annaJwt;
    private UserDTO adminUserDTO;

    @Test
    void annaAddsAndRemovesAdminAsFriend() throws Exception {
         LoginDTO login = new LoginDTO();
        login.setEmail("anna@example.com");
        login.setPassword("pass123"); 

       MvcResult result = mockMvc.perform(post("/rest/users/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(login)))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

        String jwt = result.getResponse().getContentAsString(); 

        annaJwt = result.getResponse().getContentAsString();

          User admin = userRepository.findByEmail("admin@example.com");

        adminUserDTO = new UserDTO();
        adminUserDTO.setId(admin.getId());
        adminUserDTO.setEmail(admin.getEmail());

        // === Admin hinzufügen ===
        MvcResult addResult = mockMvc.perform(put("/rest/friendList/add-Friend/")
                .header("Authorization", "Bearer " + annaJwt)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(adminUserDTO)))
            .andDo(print())
            .andExpect(status().isOk())
            .andReturn();

        String responseAdd = addResult.getResponse().getContentAsString();
        System.out.println("Response body (add): " + responseAdd);
        assertThat(responseAdd).contains("admin@example.com");

        // === Admin entfernen ===
        MvcResult removeResult = mockMvc.perform(delete("/rest/friendList/remove-Friend/")
                .header("Authorization", "Bearer " + annaJwt)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(adminUserDTO)))
            .andDo(print())
            .andExpect(status().isOk())
            .andReturn();

        String responseRemove = removeResult.getResponse().getContentAsString();
        System.out.println("Response body (remove): " + responseRemove);
    }
}
