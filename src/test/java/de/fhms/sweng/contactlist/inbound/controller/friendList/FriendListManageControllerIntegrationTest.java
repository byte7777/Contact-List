package de.fhms.sweng.contactlist.inbound.controller.friendList;

import com.fasterxml.jackson.databind.ObjectMapper;
import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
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

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Disabled
class FriendListManageControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private de.fhms.sweng.contactlist.outbound.FriendListRepository friendListRepository;

    private String annaJwt;

    @BeforeEach
    void setup() throws Exception {
        // Annahme: Users wurden per SQL eingespielt (ids 101, 103)
        // Anna einloggen und JWT holen
        var loginAnna = new de.fhms.sweng.contactlist.inbound.dto.LoginDTO();
        loginAnna.setEmail("anna@example.com");
        loginAnna.setPassword("pass123.");

        MvcResult annaLoginResult = mockMvc.perform(post("/rest/users/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(loginAnna)))
            .andExpect(status().isOk())
            .andReturn();

        annaJwt = annaLoginResult.getResponse().getContentAsString();
    }

    @Test
    void addAndRemoveFriend_success() throws Exception {
        // === Add admin (103) zur Freundesliste von Anna (101) ===
        UserDTO adminDto = new UserDTO();
        adminDto.setId(103);
        adminDto.setEmail("admin@example.com");

        // Freund hinzufügen
        MvcResult addResult = mockMvc.perform(put("/rest/friendList/add-Friend/")
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + annaJwt)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(adminDto)))
            .andExpect(status().isOk())
            .andReturn();

        String responseAdd = addResult.getResponse().getContentAsString();
        assertThat(responseAdd).contains("admin@example.com");

        // Prüfe, dass Admin jetzt in Annas Freundesliste ist
        var annasFriends = friendListRepository.findById(101).orElseThrow();
        assertThat(annasFriends.getFriendList()).extracting("id").contains(103);

        // === Freund wieder entfernen ===
        mockMvc.perform(delete("/rest/friendList/remove-Friend/")
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + annaJwt)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(adminDto)))
            .andExpect(status().isOk());

        // Prüfe, dass Admin jetzt nicht mehr in Annas Freundesliste ist
        var updatedFriends = friendListRepository.findById(101).orElseThrow();
        assertThat(updatedFriends.getFriendList()).extracting("id").doesNotContain(103);
    }
}
