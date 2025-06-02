package de.fhms.sweng.contactlist.inbound.controller.user;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import com.fasterxml.jackson.databind.ObjectMapper;

import de.fhms.sweng.contactlist.inbound.Security.JwtValidator;
import de.fhms.sweng.contactlist.inbound.dto.LoginDTO;
import de.fhms.sweng.contactlist.inbound.dto.RegisterDTO;
import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.model.Services.UserServices.UserDeleteService;
import de.fhms.sweng.contactlist.outbound.UserRepository;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.apache.tomcat.util.http.parser.Authorization;

import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;

import org.junit.jupiter.api.Test;

@SpringBootTest
@AutoConfigureMockMvc
public class DeleteUserControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private JwtValidator jwtValidator;

    @Autowired
    private UserDeleteService userDeleteService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ObjectMapper objectMapper;


    @Test
    public void testDeleteUserById_success() throws Exception {
       
        // Schritt 1: Benutzer anlegen
        RegisterDTO user = new RegisterDTO();
        user.setFirstname("John");
        user.setLastname("Doe");
        user.setEmail("testuser@example.com");
        user.setPassword("passwort123");
        user.setNumber("017612345678");
        user.setBirthday("01.01.1990");
        user.setAge(30);
        user.setNotes("delete test");

        mockMvc.perform(post("/rest/users/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(user)))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();
    
     // Schritt 2: Login + JWT
        LoginDTO loginDTO = new LoginDTO();
        loginDTO.setEmail("testuser@example.com");
        loginDTO.setPassword("passwort123");

        MvcResult loginResult = mockMvc.perform(post("/rest/users/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(loginDTO)))
                .andExpect(status().isOk())
                .andReturn();

        String jwt = loginResult.getResponse().getContentAsString();
       
        // Schritt 3: REST-Aufruf
        mockMvc.perform(delete("/rest/user/deleteUser/id/")
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + jwt))
                .andExpect(status().isOk());

        // Schritt 4: Validieren
        int id = jwtValidator.getUserId(jwt.substring(7));
        Assertions.assertFalse(userRepository.findById(id).isPresent());
    }

    @Test
    public void testDeleteUserById_invalidToken_shouldFail() throws Exception {
        mockMvc.perform(delete("/rest/user/deleteUser/id/")
                .header(HttpHeaders.AUTHORIZATION, "Bearer ungültigerToken"))
                .andExpect(status().is5xxServerError()); // oder 401, je nach Konfiguration
    }
}
