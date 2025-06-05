package de.fhms.sweng.contactlist.inbound.controller.user;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.when;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import com.fasterxml.jackson.databind.ObjectMapper;

import de.fhms.sweng.contactlist.inbound.Security.JwtValidator;
import de.fhms.sweng.contactlist.inbound.dto.LoginDTO;
import de.fhms.sweng.contactlist.inbound.dto.RegisterDTO;
import de.fhms.sweng.contactlist.model.Services.UserServices.UserUpdateService;
import de.fhms.sweng.contactlist.outbound.UserRepository;


@SpringBootTest
@AutoConfigureMockMvc
public class UpdateUserControllerIntegrationTest {

@Autowired
private MockMvc mockMvc;

@Autowired
private JwtValidator jwtValidator;

@Autowired
private UserUpdateService userService;

@Autowired
private ObjectMapper objectMapper;

@Autowired
private UserRepository userRepository;

private String token;

    @BeforeEach
    void createAndLoginUser() throws Exception {
        //Schritt 0: alles löschen
        userRepository.deleteAll();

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

        token =  "Bearer " + loginResult.getResponse().getContentAsString();
    }

    @Test
    public void updateFirstName_Success() throws Exception {
        String newName = "Max";

        mockMvc.perform(put("/rest/users/update/firstname/" + newName)
                .header(HttpHeaders.AUTHORIZATION, token))
                .andExpect(status().isOk());
    }

    @Test
    public void updateFirstName_InvalidToken() throws Exception {

        mockMvc.perform(put("/rest/users/update/firstname/Max")
                .header(HttpHeaders.AUTHORIZATION, "Bearer invalid.token"))
                .andExpect(status().isUnauthorized()); 
    }

    @Test
    public void updateLastName_Success() throws Exception {
        String lastName = "Mustermann";

        mockMvc.perform(put("/rest/users/update/lastname/" + lastName)
                .header(HttpHeaders.AUTHORIZATION, token))
                .andExpect(status().isOk());
    }

    @Test
    public void updateLastName_MissingToken() throws Exception {
        mockMvc.perform(put("/rest/users/update/lastname/Mustermann"))
                .andExpect(status().is4xxClientError());
    }

    @Test
    public void updateAge_Success() throws Exception {
        int age = 20;

        mockMvc.perform(put("/rest/users/update/age/" + age)
                .header(HttpHeaders.AUTHORIZATION, token))
                .andExpect(status().isOk());
    }

     @Test
    public void updateAge_InvalidAgeSameAge() throws Exception {
        int age = 30;

        mockMvc.perform(put("/rest/users/update/age/" + age)
                .header(HttpHeaders.AUTHORIZATION, token))
                .andExpect(status().is5xxServerError());
    }

    @Test
    public void updateAge_InvalidAge() throws Exception {
        int age = 130;

        mockMvc.perform(put("/rest/users/update/age/" + age)
                .header(HttpHeaders.AUTHORIZATION, token))
                .andExpect(status().isBadRequest());
    }

    @Test
    public void updateAge_InvalidFormat() throws Exception {
        mockMvc.perform(put("/rest/users/update/age/abc")
                .header(HttpHeaders.AUTHORIZATION, token))
                .andExpect(status().isBadRequest());
    }

     @Test
    public void updateAge_InvalidNumber() throws Exception {
        mockMvc.perform(put("/rest/users/update/age/-1")
                .header(HttpHeaders.AUTHORIZATION, token))
                .andExpect(status().isBadRequest());
    }

    @Test
    public void updateBirthday_Success() throws Exception {
    String birthday = URLEncoder.encode("01.01.2000", StandardCharsets.UTF_8);
     //  String birthday = "01.01.2000";

        mockMvc.perform(put("/rest/users/update/birthday/" + birthday)
                .header(HttpHeaders.AUTHORIZATION, token))
                .andExpect(status().isOk());
    }

    @Test
    public void updateBirthday_InvalidDate() throws Exception {
        String invalidDate = "not-a-date";

        mockMvc.perform(put("/rest/users/update/birthday/" + invalidDate)
                .header(HttpHeaders.AUTHORIZATION, token))
                .andExpect(status().isBadRequest());
    }

    @Test
    public void updateNumber_Success() throws Exception {
        String number = "+491701234567";

        mockMvc.perform(put("/rest/users/update/number/" + number)
                .header(HttpHeaders.AUTHORIZATION, token))
                .andExpect(status().isOk());
    }

      @Test
    public void updateNumber_InvalidNumber() throws Exception {
        String number = "1";

        mockMvc.perform(put("/rest/users/update/number/" + number)
                .header(HttpHeaders.AUTHORIZATION, token))
                .andExpect(status().isBadRequest());
    }

    @Test
    public void updateNumber_Unauthorized() throws Exception {
        mockMvc.perform(put("/rest/users/update/number/1234567890"))
                .andExpect(status().is4xxClientError());
    }

    @Test
    public void updateEmail_Success() throws Exception {
        String email = "test@example.com";

        mockMvc.perform(put("/rest/users/update/email/" + email)
                .header(HttpHeaders.AUTHORIZATION, token))
                .andExpect(status().isOk());
    }

    @Test
    public void updateEmail_BadEmail() throws Exception {
        String badEmail = "notanemail";

        mockMvc.perform(put("/rest/users/update/email/" + badEmail)
                .header(HttpHeaders.AUTHORIZATION, token))
                .andExpect(status().isBadRequest());
    }

    @Test
    public void updateNotes_Success() throws Exception {
        String notes = "Some notes";

        mockMvc.perform(put("/rest/users/update/notes/" + notes)
                .header(HttpHeaders.AUTHORIZATION, token))
                .andExpect(status().isOk());
    }

    @Test
    public void updateNotes_Empty() throws Exception {
        String emptyNote = "";

        mockMvc.perform(put("/rest/users/update/notes/" + emptyNote)
                .header(HttpHeaders.AUTHORIZATION, token))
                .andExpect(status().is5xxServerError());
    }

}
