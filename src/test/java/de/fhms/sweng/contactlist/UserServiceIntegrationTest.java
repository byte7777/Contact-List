/* package de.fhms.sweng.contactlist;  
// src/test/java/com/example/demo/UserServiceIntegrationTest.java

import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.outbound.UserRepository;

@SpringBootTest
@AutoConfigureMockMvc
public class UserServiceIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    private User testUser;

    @BeforeEach
    void setUp() {
        userRepository.deleteAll();
        testUser = new User();
        testUser.setEmail("alice@example.com");
        testUser.setPremiumUser(true);
        testUser.setPremiumUntil(LocalDate.now().minusDays(1)); // abgelaufen
        testUser = userRepository.save(testUser);
    }

    @Test
    void getOneUserById_returnsUserAndResetsPremium() throws Exception {
        mockMvc.perform(get("/api/users/{id}", testUser.getId())
                .accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(testUser.getId()))
            .andExpect(jsonPath("$.email").value("alice@example.com"))
            .andExpect(jsonPath("$.premiumUser").value(false)); // after expiration
    }

    @Test
    void getOneUserById_notFound() throws Exception {
        mockMvc.perform(get("/api/users/{id}", 9999)
                .accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNotFound());
    }

    @Test
    void getOneUserByEmail_returnsUser() throws Exception {
        mockMvc.perform(get("/api/users/email")
                .param("email", "alice@example.com")
                .accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.email").value("alice@example.com"));
    }

    @Test
    void getOneUserByEmail_notFound() throws Exception {
        mockMvc.perform(get("/api/users/email")
                .param("email", "bob@example.com")
                .accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNotFound());
    }

    @Test
    void getEmailById_returnsEmail() throws Exception {
        mockMvc.perform(get("/api/users/{id}/email", testUser.getId())
                .accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.email").value("alice@example.com"));
    }

    @Test
    void getEmailById_notFound() throws Exception {
        mockMvc.perform(get("/api/users/{id}/email", 9999)
                .accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNotFound());
    }
} 
*/
