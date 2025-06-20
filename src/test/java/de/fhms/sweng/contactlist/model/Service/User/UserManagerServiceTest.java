package de.fhms.sweng.contactlist.model.Service.User;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.junit.jupiter.api.Assertions.*;

import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.Mockito.*;

import java.net.PasswordAuthentication;
import java.time.LocalDate;
import java.util.Optional;

import org.mockito.Mock;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;

import de.fhms.sweng.contactlist.inbound.dto.AddressDTO;
import de.fhms.sweng.contactlist.inbound.dto.RegisterDTO;
import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.model.EventPublisher.EventType;
import de.fhms.sweng.contactlist.model.EventPublisher.Outbox.OutboxEventService;
import de.fhms.sweng.contactlist.model.Exception.AlreadyExisitsException;
import de.fhms.sweng.contactlist.model.Exception.NotFoundException;
import de.fhms.sweng.contactlist.model.Services.UserServices.UserManageService;
import de.fhms.sweng.contactlist.model.externalApiClients.FeignClients.address.AddressValidationService;
import de.fhms.sweng.contactlist.outbound.UserRepository;

@ExtendWith(MockitoExtension.class)
@SpringBootTest
class UserManageServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private OutboxEventService eventPublisher;

    @Mock
    private AuthenticationManager authenticationManager;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserManageService userService;

    @Mock
    private AddressValidationService addressValidationService;


    private RegisterDTO testUserDTO;
    private User testUser;

    @BeforeEach
    void setUp() {
        testUserDTO = new RegisterDTO("John", "Doe", "john.doe@example.com", 1);
        testUser = new User("John", "Doe", 30, "john.doe@example.com");
        testUser.setId(1);
    }

    // ---------------------------
    // registerUser(...) Tests
    // ---------------------------

    @Test
    void testRegisterUser_Success() throws Exception {
        when(userRepository.findByEmail(testUserDTO.getEmail()))
            .thenReturn(null)      // existiert nicht
            .thenReturn(testUser); // nach dem Speichern vorhanden
        when(userRepository.save(any(User.class))).thenReturn(testUser);

        UserDTO result = userService.registerUser(testUserDTO);

        assertNotNull(result);
        assertEquals("John", result.getFirstname());
        verify(userRepository).save(any(User.class));
        verify(eventPublisher).publish(eq(1), eq(EventType.USER_CREATED), any());
    }

    @Test
    void testRegisterUser_AlreadyExists() {
        when(userRepository.findByEmail(testUserDTO.getEmail())).thenReturn(testUser);

        AlreadyExisitsException ex = assertThrows(AlreadyExisitsException.class, () -> {
            userService.registerUser(testUserDTO);
        });

        assertEquals("User already exists", ex.getMessage());
    }

    @Test
    void testRegisterUser_NullDTO() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> {
            userService.registerUser(null);
        });

        assertEquals("User was null", ex.getMessage());
    }



    // ---------------------------
    // loginUser(...) Tests
    // ---------------------------

    @Test
    void testLoginUser_Success() throws Exception {
        when(authenticationManager.authenticate(any())).thenReturn(null); // Simuliere Authentifizierung
        when(userRepository.findByEmail(testUserDTO.getEmail())).thenReturn(testUser);

        UserDTO result = userService.loginUser(testUserDTO.getEmail(), "password");

        assertNotNull(result);
        assertEquals("John", result.getFirstname());
    }

    @Test
    void testLoginUser_UserNotFound() {
        when(authenticationManager.authenticate(any())).thenReturn(null);
        when(userRepository.findByEmail(testUserDTO.getEmail())).thenReturn(null);

        NotFoundException ex = assertThrows(NotFoundException.class, () -> {
            userService.loginUser(testUserDTO.getEmail(), "password");
        });

        assertEquals("User was not found", ex.getMessage());
    }

    @Test
    void testLoginUser_AuthenticationFails() {
        when(authenticationManager.authenticate(any())).thenThrow(new RuntimeException("Auth failed"));

        RuntimeException ex = assertThrows(RuntimeException.class, () -> {
            userService.loginUser(testUserDTO.getEmail(), "wrongpassword");
        });

        assertEquals("Auth failed", ex.getMessage());
    }

    
    // -------------------------------
    // Tests für changePw(...)
    // -------------------------------

    @Test
    void testChangePw_Success() {
        String rawPassword = "newPassword";
        String encodedNewPassword = "encodedNewPassword";

        when(userRepository.findById(1)).thenReturn(Optional.of(testUser));
        when(passwordEncoder.encode(rawPassword)).thenReturn(encodedNewPassword);

        userService.changePw(rawPassword, 1);

        verify(userRepository).save(argThat(user -> encodedNewPassword.equals(user.getPassword())));
    }

    @Test
    void testChangePw_UserNotFound() {
        when(userRepository.findById(99)).thenReturn(Optional.empty());

        NotFoundException ex = assertThrows(NotFoundException.class, () -> {
            userService.changePw("newPassword", 99);
        });

        assertEquals("User was not found", ex.getMessage());
    }

  /*  @Test
    void testChangePw_SamePassword() {
        String rawPassword = "samePw";
        testUser.setPassword("encodedSamePw");

        when(userRepository.findById(1)).thenReturn(Optional.of(testUser));
        when(passwordEncoder.encode(rawPassword)).thenReturn("encodedSamePw");

        AlreadyExisitsException ex = assertThrows(AlreadyExisitsException.class, () -> {
            userService.changePw(rawPassword, 1);
        });

        assertEquals("New password is not alwoed to be the same as the old one", ex.getMessage());
    } */

    // -------------------------------
    // Tests für addPremiumToUserById(...)
    // -------------------------------

    @Test
    void testAddPremiumToUserById_UserWithoutPremium() {
        testUser.setPremiumUser(false);
        testUser.setPremiumUntil(null);

        when(userRepository.findById(1)).thenReturn(Optional.of(testUser));

        UserDTO result = userService.addPremiumToUserById(1);

        assertTrue(result.isPremiumUser());
        verify(userRepository).save(any());
    }

    @Test
    void testAddPremiumToUserById_UserWithPremium() {
        testUser.setPremiumUser(true);
        testUser.setPremiumUntil(LocalDate.now().plusDays(10));

        LocalDate previous = testUser.getPremiumUntil();
        when(userRepository.findById(1)).thenReturn(Optional.of(testUser));

        UserDTO result = userService.addPremiumToUserById(1);

        assertTrue(result.isPremiumUser());
        assertEquals(previous.plusMonths(1), testUser.getPremiumUntil());
        verify(userRepository).save(any());
    }

    @Test
    void testAddPremiumToUserById_UserNotFound() {
        when(userRepository.findById(42)).thenReturn(Optional.empty());

        NotFoundException ex = assertThrows(NotFoundException.class, () -> {
            userService.addPremiumToUserById(42);
        });

        assertEquals("User with id 42 was not found inside the db", ex.getMessage());
    }

    @Test
    void testSetInvalidEmail_ThrowsException() {
        String invalidEmail = "invalid-email"; // kein @ enthalten

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            testUser.setEmail(invalidEmail);
        });

        assertEquals("Illegal E-Mail: " + invalidEmail, exception.getMessage());
    }

    @Test
    void testSetInvalidPhoneNumber_ThrowsException() {
        String invalidNumber = "abc123!"; // enthält ungültige Zeichen

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            testUser.setNumber(invalidNumber);
        });

        assertEquals("Illegal Handynummer: " + invalidNumber, exception.getMessage());
    }

   /*  @Test //TODO need fix !!
    void testRegisterUser_WithAddress() throws Exception {
        AddressDTO address = new AddressDTO();
        address.setStreet("Hohe Straße 1");
        address.setCity("Köln");
        address.setZipCode("50667");
        address.setState("Nordrhein-Westfalen");
        address.setCountry("de"); // wichtig für die API!

        testUserDTO.setAddressDTO(address);

        when(userRepository.findByEmail(anyString()))
            .thenReturn(null) // Vor Registrierung nicht vorhanden
            .thenReturn(testUser);
        when(userRepository.save(any(User.class))).thenReturn(testUser);

        UserDTO result = userService.registerUser(testUserDTO);

        assertNotNull(result);
        verify(userRepository).save(argThat(user -> user.getAddress() != null &&
            "Köln".equals(user.getAddress().getCity())));
    } */

}
