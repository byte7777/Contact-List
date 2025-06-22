package de.fhms.sweng.contactlist.inbound.controller.friendList;

import com.fasterxml.jackson.databind.ObjectMapper;
import de.fhms.sweng.contactlist.inbound.dto.LoginDTO;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;

@SpringBootTest
@AutoConfigureMockMvc(addFilters = true)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@Transactional
@Disabled
class FriendListControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    private String annaJwt;

    @Test
    void shouldReturnOneFriendById() throws Exception {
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


        mockMvc.perform(get("/rest/friendList/getOneFriend/101/102")
                .header("Authorization", "Bearer " + annaJwt))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(102))
            .andExpect(jsonPath("$.email").value("max@example.com"))
            .andExpect(jsonPath("$.firstname").value("Max"))
            .andExpect(jsonPath("$.lastname").value("Beispiel"))
            .andDo(print());
    }

    @Test
    void shouldReturnAllFriendsForUser() throws Exception {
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


        mockMvc.perform(get("/rest/friendList/getAll/101")
                .header("Authorization", "Bearer " + annaJwt))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.length()").value(1))
            .andExpect(jsonPath("$[0].id").value(102))
            .andExpect(jsonPath("$[0].email").value("max@example.com"))
            .andDo(print());
    }

    @Test
    void shouldReturnTrueIfUsersAreFriends() throws Exception {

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


        mockMvc.perform(get("/rest/friendList/isFriends/101/102")
                .header("Authorization", "Bearer " + annaJwt))
            .andExpect(status().isOk())
            .andExpect(content().string("true"))
            .andDo(print());
    }
}
