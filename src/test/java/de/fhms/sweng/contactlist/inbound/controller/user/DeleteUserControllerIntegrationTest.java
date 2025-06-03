package de.fhms.sweng.contactlist.inbound.controller.user;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.web.bind.annotation.DeleteMapping;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;

import de.fhms.sweng.contactlist.inbound.Security.JwtValidator;
import de.fhms.sweng.contactlist.inbound.dto.LoginDTO;
import de.fhms.sweng.contactlist.inbound.dto.RegisterDTO;
import de.fhms.sweng.contactlist.model.Services.UserServices.UserDeleteService;
import de.fhms.sweng.contactlist.outbound.UserRepository;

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

    private String jwt;

    @BeforeEach
    void createAndLoginUser() throws Exception {
        //Schritt 0: alles sauber machen
        userRepository.deleteAll();
        
        // Schritt 1: Benutzer anlegen
        RegisterDTO user = new RegisterDTO();
        user.setFirstname("John");
        user.setLastname("Doe");
        user.setEmail("testuser@example.com");
        user.setPassword("passwort123");
        user.setNumber("491701234567");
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

        jwt = loginResult.getResponse().getContentAsString();
    }

    @Test
    public void testDeleteUserById_success() throws Exception {
        //Schritt 0: id speichern
        int id = jwtValidator.getUserId(jwt);

        // Schritt 1: Delete User 
        mockMvc.perform(delete("/rest/user/deleteUser")
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + jwt))
                .andExpect(status().isOk());

        // Schritt 2: Validieren
        Assertions.assertFalse(userRepository.findById(id).isPresent());
    }

    @Test
    public void testDeleteUserById_invalidToken_shouldFail() throws Exception {
        mockMvc.perform(delete("/rest/user/deleteUser/email")
                .header(HttpHeaders.AUTHORIZATION, "Bearer ungültigerToken"))
                .andExpect(status().isUnauthorized()); 
    }


}
