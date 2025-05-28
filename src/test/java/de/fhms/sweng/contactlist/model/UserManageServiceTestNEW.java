package de.fhms.sweng.contactlist.model;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.MockitoAnnotations;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;

import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.EventPublisher.EventPublisher;
import de.fhms.sweng.contactlist.model.Exception.AlreadyExisitsException;
import de.fhms.sweng.contactlist.model.Exception.NotFoundException;
import de.fhms.sweng.contactlist.model.Services.UserServices.UserManageService;
import de.fhms.sweng.contactlist.outbound.UserRepository;

public class UserManageServiceTestNEW {

    @Mock
    private UserRepository userRepository;

    @Mock
    private EventPublisher eventPublisher;

    @Mock
    private AuthenticationManager authenticationManager;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserManageService userService; // Deine Service-Klasse

    private User testUser;
    private UserDTO testUserDTO;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);  // Initialisiert Mocks

        // Erstelle ein Testobjekt UserDTO
        testUserDTO = new UserDTO(1, "John", "Doe", "john.doe@example.com", 30);
        
        // Erstelle ein Testobjekt User
        testUser = new User("John", "Doe", 30, "john.doe@example.com");
    }

    @Test
    void testRegisterUser_Success() throws AlreadyExisitsException, NotFoundException {
        // Arrange
        when(userRepository.save(any(User.class))).thenReturn(testUser);
        when(userRepository.findByEmail(testUserDTO.getEmail())).thenReturn(null); // Keine Duplikate

        // Act
        UserDTO registeredUser = userService.registerUser(testUserDTO);

        // Assert
        assertNotNull(registeredUser);
        assertEquals("John", registeredUser.getFirstname());
        verify(userRepository, times(1)).save(any(User.class));
       // verify(eventPublisher, times(1)).publish(eq("User"), eq(testUser.getId()), eq(EventType.USER_CREATED), any());
    } //TODO

    @Test
    void testRegisterUser_AlreadyExists() throws AlreadyExisitsException {
        // Arrange
        when(userRepository.findByEmail(testUserDTO.getEmail())).thenReturn(testUser); // Benutzer existiert bereits

        // Act & Assert
        AlreadyExisitsException exception = assertThrows(AlreadyExisitsException.class, () -> {
            userService.registerUser(testUserDTO);
        });
        assertEquals("User already exists", exception.getMessage());
    }

    @Test
    void testLoginUser_Success() throws NotFoundException {
        // Arrange
        when(userRepository.findByEmail(testUserDTO.getEmail())).thenReturn(testUser);
        when(authenticationManager.authenticate(any(UsernamePasswordAuthenticationToken.class))).thenReturn(null);

        // Act
        UserDTO loggedInUser = userService.loginUser(testUserDTO.getEmail(), "password");

        // Assert
        assertNotNull(loggedInUser);
        assertEquals(testUser.getEmail(), loggedInUser.getEmail());
        verify(authenticationManager, times(1)).authenticate(any(UsernamePasswordAuthenticationToken.class));
    }

    @Test
    void testLoginUser_NotFound() throws NotFoundException {
        // Arrange
        when(userRepository.findByEmail(testUserDTO.getEmail())).thenReturn(null); // Benutzer existiert nicht

        // Act & Assert
        NotFoundException exception = assertThrows(NotFoundException.class, () -> {
            userService.loginUser(testUserDTO.getEmail(), "password");
        });
        assertEquals("User was not found", exception.getMessage());
    }

    @Test
    void testChangePw_Success() {
        // Arrange
        String newPassword = "newPassword123";
        when(userRepository.findById(testUser.getId())).thenReturn(java.util.Optional.of(testUser));
        when(passwordEncoder.encode(newPassword)).thenReturn("encodedNewPassword");

        // Act
        userService.changePw(newPassword, testUser.getId());

        // Assert
        assertEquals("encodedNewPassword", testUser.getPassword());
        verify(userRepository, times(1)).save(testUser);
    }

    @Test
    void testChangePw_SamePassword() {
        // Arrange
        String newPassword = testUser.getPassword(); // Das gleiche Passwort wie das alte
        when(userRepository.findById(testUser.getId())).thenReturn(java.util.Optional.of(testUser));

        // Act & Assert
        AlreadyExisitsException exception = assertThrows(AlreadyExisitsException.class, () -> {
            userService.changePw(newPassword, testUser.getId());
        });
        assertEquals("New password is not allowed to be the same as the old one", exception.getMessage());
    }

    @Test
    void testAddPremiumToUserById_Success() {
        // Arrange
        LocalDate premiumUntil = LocalDate.now().plusMonths(1);
        testUser.setPremiumUser(false); // Der Benutzer hat noch kein Premium
        testUser.setPremiumUntil(LocalDate.now());
        when(userRepository.findById(testUser.getId())).thenReturn(java.util.Optional.of(testUser));
        when(userRepository.save(testUser)).thenReturn(testUser);

        // Act
        UserDTO updatedUser = userService.addPremiumToUserById(testUser.getId());

        // Assert
        assertTrue(updatedUser.isPremiumUser());
        assertNotNull(updatedUser.getPremiumUntil());
        assertTrue(updatedUser.getPremiumUntil().isAfter(LocalDate.now()));
        verify(userRepository, times(1)).save(testUser);
    }

    @Test
    void testAddPremiumToUserById_AlreadyPremium() {
        // Arrange
        LocalDate premiumUntil = LocalDate.now().plusMonths(1);
        testUser.setPremiumUser(true); // Der Benutzer hat bereits Premium
        testUser.setPremiumUntil(premiumUntil);
        when(userRepository.findById(testUser.getId())).thenReturn(java.util.Optional.of(testUser));
        when(userRepository.save(testUser)).thenReturn(testUser);

        // Act
        UserDTO updatedUser = userService.addPremiumToUserById(testUser.getId());

        // Assert
        assertTrue(updatedUser.isPremiumUser());
        assertEquals(premiumUntil.plusMonths(1), updatedUser.getPremiumUntil());
        verify(userRepository, times(1)).save(testUser);
    }

    @Test
    void testAddPremiumToUserById_NotFound() {
        // Arrange
        when(userRepository.findById(testUser.getId())).thenReturn(java.util.Optional.empty()); // Benutzer existiert nicht

        // Act & Assert
        NotFoundException exception = assertThrows(NotFoundException.class, () -> {
            userService.addPremiumToUserById(testUser.getId());
        });
        assertEquals("User with id " + testUser.getId() + " was not found inside the db", exception.getMessage());
    }
}
