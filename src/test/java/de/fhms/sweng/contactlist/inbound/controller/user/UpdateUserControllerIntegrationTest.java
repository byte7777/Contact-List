package de.fhms.sweng.contactlist.inbound.controller.user;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.HttpHeaders;
import org.springframework.test.web.servlet.MockMvc;

import de.fhms.sweng.contactlist.inbound.Security.JwtValidator;
import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.Services.UserServices.UserUpdateService;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class UpdateUserControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private JwtValidator jwtValidator;

    @Autowired
    private UserUpdateService userService;

    private final String token = "Bearer valid.jwt.token";
    private final int userId = 42;

    private UserDTO mockUserDto() {
        UserDTO user = new UserDTO();
        user.setId(userId);
        return user;
    }

    @Test
    public void updateFirstName_Success() throws Exception {
        String newName = "Max";
        when(jwtValidator.getUserId("valid.jwt.token")).thenReturn(userId);
        when(userService.updateFirstNameById(userId, newName)).thenReturn(mockUserDto());

        mockMvc.perform(put("/rest/user/update/firstname/" + newName)
                .header(HttpHeaders.AUTHORIZATION, token))
                .andExpect(status().isOk());
    }

    @Test
    public void updateFirstName_InvalidToken() throws Exception {
        when(jwtValidator.getUserId("invalid.token")).thenThrow(new RuntimeException("Invalid"));

        mockMvc.perform(put("/rest/user/update/firstname/Max")
                .header(HttpHeaders.AUTHORIZATION, "Bearer invalid.token"))
                .andExpect(status().is5xxServerError());
    }

    @Test
    public void updateLastName_Success() throws Exception {
        String lastName = "Mustermann";
        when(jwtValidator.getUserId("valid.jwt.token")).thenReturn(userId);
        when(userService.updateLastNameById(userId, lastName)).thenReturn(mockUserDto());

        mockMvc.perform(put("/rest/user/update/lastname/" + lastName)
                .header(HttpHeaders.AUTHORIZATION, token))
                .andExpect(status().isOk());
    }

    @Test
    public void updateLastName_MissingToken() throws Exception {
        mockMvc.perform(put("/rest/user/update/lastname/Mustermann"))
                .andExpect(status().is4xxClientError());
    }

    @Test
    public void updateAge_Success() throws Exception {
        int age = 30;
        when(jwtValidator.getUserId("valid.jwt.token")).thenReturn(userId);
        when(userService.updateAgeById(userId, age)).thenReturn(mockUserDto());

        mockMvc.perform(put("/rest/user/update/age/" + age)
                .header(HttpHeaders.AUTHORIZATION, token))
                .andExpect(status().isOk());
    }

    @Test
    public void updateAge_InvalidFormat() throws Exception {
        mockMvc.perform(put("/rest/user/update/age/notanumber")
                .header(HttpHeaders.AUTHORIZATION, token))
                .andExpect(status().isBadRequest());
    }

    @Test
    public void updateBirthday_Success() throws Exception {
        String birthday = "2000-01-01";
        when(jwtValidator.getUserId("valid.jwt.token")).thenReturn(userId);
        when(userService.updateBirthdayById(userId, birthday)).thenReturn(mockUserDto());

        mockMvc.perform(put("/rest/user/update/birthday/" + birthday)
                .header(HttpHeaders.AUTHORIZATION, token))
                .andExpect(status().isOk());
    }

    @Test
    public void updateBirthday_InvalidDate() throws Exception {
        String invalidDate = "not-a-date";
        when(jwtValidator.getUserId("valid.jwt.token")).thenReturn(userId);
        when(userService.updateBirthdayById(userId, invalidDate)).thenThrow(new IllegalArgumentException("Invalid date"));

        mockMvc.perform(put("/rest/user/update/birthday/" + invalidDate)
                .header(HttpHeaders.AUTHORIZATION, token))
                .andExpect(status().is5xxServerError());
    }

    @Test
    public void updateNumber_Success() throws Exception {
        String number = "1234567890";
        when(jwtValidator.getUserId("valid.jwt.token")).thenReturn(userId);
        when(userService.updateNumberById(userId, number)).thenReturn(mockUserDto());

        mockMvc.perform(put("/rest/user/update/number/" + number)
                .header(HttpHeaders.AUTHORIZATION, token))
                .andExpect(status().isOk());
    }

    @Test
    public void updateNumber_Unauthorized() throws Exception {
        mockMvc.perform(put("/rest/user/update/number/1234567890"))
                .andExpect(status().is4xxClientError());
    }

    @Test
    public void updateEmail_Success() throws Exception {
        String email = "test@example.com";
        when(jwtValidator.getUserId("valid.jwt.token")).thenReturn(userId);
        when(userService.updateEmailById(userId, email)).thenReturn(mockUserDto());

        mockMvc.perform(put("/rest/user/update/email/" + userId + "/" + email)
                .header(HttpHeaders.AUTHORIZATION, token))
                .andExpect(status().isOk());
    }

    @Test
    public void updateEmail_BadEmail() throws Exception {
        String badEmail = "notanemail";
        when(jwtValidator.getUserId("valid.jwt.token")).thenReturn(userId);
        when(userService.updateEmailById(userId, badEmail)).thenThrow(new IllegalArgumentException("Invalid email"));

        mockMvc.perform(put("/rest/user/update/email/" + userId + "/" + badEmail)
                .header(HttpHeaders.AUTHORIZATION, token))
                .andExpect(status().is5xxServerError());
    }

    @Test
    public void updateNotes_Success() throws Exception {
        String notes = "Some notes";
        when(jwtValidator.getUserId("valid.jwt.token")).thenReturn(userId);
        when(userService.updateNotesById(userId, notes)).thenReturn(mockUserDto());

        mockMvc.perform(put("/rest/user/update/notes/" + userId + "/" + notes)
                .header(HttpHeaders.AUTHORIZATION, token))
                .andExpect(status().isOk());
    }

    @Test
    public void updateNotes_Empty() throws Exception {
        String emptyNote = "";
        when(jwtValidator.getUserId("valid.jwt.token")).thenReturn(userId);
        when(userService.updateNotesById(userId, emptyNote)).thenThrow(new IllegalArgumentException("Note is empty"));

        mockMvc.perform(put("/rest/user/update/notes/" + userId + "/" + emptyNote)
                .header(HttpHeaders.AUTHORIZATION, token))
                .andExpect(status().is5xxServerError());
    }
}
