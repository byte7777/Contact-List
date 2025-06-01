package de.fhms.sweng.contactlist.inbound.controller.user;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.web.context.WebApplicationContext;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;

import java.util.Arrays;

import com.fasterxml.jackson.databind.ObjectMapper;

import de.fhms.sweng.contactlist.inbound.Security.JwtValidator;
import de.fhms.sweng.contactlist.inbound.dto.AddressDTO;
import de.fhms.sweng.contactlist.inbound.dto.LoginDTO;
import de.fhms.sweng.contactlist.inbound.dto.RegisterDTO;
import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.Role;
import de.fhms.sweng.contactlist.outbound.UserRepository;
import jakarta.transaction.Transactional;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@Transactional
@ActiveProfiles("test")
public class AuthControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtValidator jwtValidator;

    @BeforeEach
    void cleanDatabase() {
        userRepository.deleteAll();
    }

    @Autowired
private WebApplicationContext context;

    //check if the controller is loaded -> more of a testing test ? ig this makes sense ?
    @Test
    void printLoadedBeans() {
        Arrays.stream(context.getBeanDefinitionNames())
            .filter(name -> name.toLowerCase().contains("auth"))
            .forEach(System.out::println);
    }

@Test
void registerUser_shouldReturnValidJwt() {
    try {
        RegisterDTO registerDTO = new RegisterDTO();
        registerDTO.setFirstname("John");
        registerDTO.setLastname("Doe");
        registerDTO.setEmail("user1@example.com");
        registerDTO.setPassword("MyStrongPassword123!");
        registerDTO.setNumber("017612345678");
        registerDTO.setBirthday("01.01.1990");
        registerDTO.setAge(34);
        registerDTO.setNotes("Test user");

        AddressDTO address = new AddressDTO();
        address.setStreet("Musterstraße");
        address.setCity("Musterstadt");
        address.setZipCode("12345");
        address.setCountry("Deutschland");
        registerDTO.setAddressDTO(address);

        MvcResult result = mockMvc.perform(post("/rest/users/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(registerDTO)))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

    String jwt = result.getResponse().getContentAsString();

    assertTrue(jwtValidator.isValidJWT(jwt));
    assertEquals("user1@example.com", jwtValidator.getUserEmail(jwt));
    assertEquals("USER", jwtValidator.getUserRole(jwt));


    } catch (Exception e) {
        e.printStackTrace();
        fail("Test failed due to exception: " + e.getMessage());
    }
}



   @Test
    void loginUser_shouldReturnValidJwt() throws Exception {
        // 1. Benutzer zuerst registrieren
        RegisterDTO registerDTO = new RegisterDTO();
        registerDTO.setFirstname("Jane");
        registerDTO.setLastname("Doe");
        registerDTO.setEmail("user2@example.com");
        registerDTO.setPassword("LoginPassword456!");
        registerDTO.setNumber("017698765432");
        registerDTO.setBirthday("15.03.1995");
        registerDTO.setAge(29);
        registerDTO.setNotes("Zweiter Testuser");

        AddressDTO address = new AddressDTO();
        address.setStreet("Testweg");
        address.setCity("Beispielstadt");
        address.setZipCode("54321");
        address.setCountry("Deutschland");
        registerDTO.setAddressDTO(address);

        mockMvc.perform(post("/rest/users/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(registerDTO)))
                .andDo(print())
                .andExpect(status().isOk());

        // 2. Jetzt einloggen mit LoginDTO
        LoginDTO loginDTO = new LoginDTO();
        loginDTO.setEmail("user2@example.com");
        loginDTO.setPassword("LoginPassword456!");

        MvcResult result = mockMvc.perform(post("/rest/users/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(loginDTO)))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

    String jwt = result.getResponse().getContentAsString();
        
    assertTrue(jwtValidator.isValidJWT(jwt));
    assertEquals("user2@example.com", jwtValidator.getUserEmail(jwt));
    assertEquals("USER", jwtValidator.getUserRole(jwt));
    }

}

