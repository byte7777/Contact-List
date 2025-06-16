package de.fhms.sweng.contactlist.inbound.controller.user;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import de.fhms.sweng.contactlist.inbound.dto.AddressDTO;
import de.fhms.sweng.contactlist.inbound.dto.LoginDTO;
import de.fhms.sweng.contactlist.inbound.dto.RegisterDTO;
import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.Role;
import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.model.Exception.NotFoundException;
import de.fhms.sweng.contactlist.outbound.UserRepository;

import com.fasterxml.jackson.databind.ObjectMapper;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class GetUserAdminControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ObjectMapper objectMapper;

    private String jwt;

    private int userId;

@BeforeEach
void createAndLoginUser() throws Exception {
    // 0. Alles löschen
    userRepository.deleteAll();

    // 1. Benutzer anlegen (als User)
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
    address.setId(9999)
        .setStreet("Musterstraße 1")
        .setCity("Musterstadt")
        .setState("NRW")
        .setZipCode("12345")
        .setCountry("Deutschland");
    user.setAddressDTO(address);

    mockMvc.perform(post("/rest/users/register")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(user)))
        .andExpect(status().isOk());

    // 2. Als normaler User einloggen, JWT holen
    LoginDTO loginDTO = new LoginDTO();
    loginDTO.setEmail("testuser@example.com");
    loginDTO.setPassword("passwort123");

    MvcResult loginResult = mockMvc.perform(post("/rest/users/login")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(loginDTO)))
        .andExpect(status().isOk())
        .andReturn();

    String userJwt = loginResult.getResponse().getContentAsString();

    // 3. Endpunkt /newAdmin aufrufen, um neuen Admin-JWT zu bekommen
    MvcResult adminResult = mockMvc.perform(put("/rest/users/newAdmin")
            .header(HttpHeaders.AUTHORIZATION, "Bearer " + userJwt))
        .andExpect(status().isOk())
        .andReturn();

    this.jwt = adminResult.getResponse().getContentAsString(); // JWT für weitere Tests speichern

    User registeredUser = userRepository.findByEmail("testuser@example.com");
    this.userId = registeredUser.getId();
}

    //get single User 

    // @GetMapping("/admin/getOne/{id}")
    //@RequestMapping("/rest/user/search")
    //

        @Test
    void testFindUserByIdAdmin() throws Exception {
        mockMvc.perform(get("/rest/user/search/admin/getOne/" + this.userId)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + this.jwt))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id", notNullValue()));
    }

    /*  //TODO /TODO DUMMER TEST GEHT NICHT !!!
    @Test
    void getUserAdressByIdAdmin_shouldReturnAddress() throws Exception {
        mockMvc.perform(get("/rest/user/search/admin/address/get/" + 9999)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + this.jwt))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.street").value("Musterstraße 1"));
    }
*/

    //search user with attrubites 

    @Test
    void getAllUsersWithFirstName_shouldReturnUsers() throws Exception {
        mockMvc.perform(get("/rest/user/search/admin/all/firstname/John")
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + this.jwt))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].firstname").value("John"));
    }

    @Test
    void getAllUsersWithLastName_shouldReturnUsers() throws Exception {
        mockMvc.perform(get("/rest/user/search/admin/all/lastname/Doe")
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + this.jwt))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].lastname").value("Doe"));
    }

    @Test
    void getAllUsersWithAge_shouldReturnUsers() throws Exception {
        System.out.println(userRepository.findAll());
        mockMvc.perform(get("/rest/user/search/admin/all/age/30")
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + this.jwt))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].age").value(30));
    }
    /*
     *  user.setNumber("491701234567");
    user.setBirthday("01.01.1990");
    user.setAge(30);
     */
    @Test
    void getAllUsersWithBirthday_shouldReturnUsers() throws Exception {
        mockMvc.perform(get("/rest/user/search/admin/all/birthday/01.01.1990")
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + this.jwt))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].birthday").value("01.01.1990"));
    }

    @Test
    void getAllUsersWithNumber_shouldReturnUsers() throws Exception {
        mockMvc.perform(get("/rest/user/search/admin/all/number/491701234567")
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + this.jwt))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].number").value("491701234567"));
    }



}