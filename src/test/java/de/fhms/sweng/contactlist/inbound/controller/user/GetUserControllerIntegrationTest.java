package de.fhms.sweng.contactlist.inbound.controller.user;

import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.notNullValue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;

import de.fhms.sweng.contactlist.inbound.dto.AddressDTO;
import de.fhms.sweng.contactlist.inbound.dto.LoginDTO;
import de.fhms.sweng.contactlist.inbound.dto.RegisterDTO;
import de.fhms.sweng.contactlist.outbound.AddressRepository;
import de.fhms.sweng.contactlist.outbound.UserRepository;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class GetUserControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private AddressRepository addressRepo;

    private String jwt;

    private Integer userId;

    @BeforeEach
    void createAndLoginUser() throws Exception {
        //Schritt 0: alles sauber machen
        userRepository.deleteAll();
        addressRepo.deleteAll();
        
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
        AddressDTO address = new AddressDTO();
        address.setId(1)
            .setStreet("Musterstraße 1")
            .setCity("Musterstadt")
            .setState("NRW")
            .setZipCode("12345")
            .setCountry("Deutschland");
        user.setAddressDTO(address);

        mockMvc.perform(post("/rest/users/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(user)))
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
    void testFindUserById() throws Exception {
        mockMvc.perform(get("/rest/user/search/getOne/")
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + jwt))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email", is("testuser@example.com")))
                .andExpect(jsonPath("$.id", notNullValue()));
    }

    @Test
    void testFindUsersByEmail() throws Exception {
        mockMvc.perform(get("/rest/user/search/get/")
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + jwt))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email", is("testuser@example.com")))
                .andExpect(jsonPath("$.id", notNullValue()));
    }

    /* 
    @Test
    void testGetUserAdressById() throws Exception {
        mockMvc.perform(get("/rest/user/search/adress")
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + jwt))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", notNullValue()));
    }*/

}
