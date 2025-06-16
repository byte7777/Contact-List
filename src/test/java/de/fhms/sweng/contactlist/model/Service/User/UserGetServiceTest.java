package de.fhms.sweng.contactlist.model.Service.User;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static org.mockito.ArgumentMatchers.any;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;

import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.Exception.NotFoundException;
import de.fhms.sweng.contactlist.model.Services.UserServices.UserGetService;
import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.outbound.UserRepository;

@ExtendWith(MockitoExtension.class)
@SpringBootTest
public class UserGetServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserGetService userService;

    private User testUser;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);  // Initialisiert Mocks
        testUser = new User();
        testUser.setId(1);
        testUser.setEmail("testuser@example.com");
    }

    @Test
    void testGetEmailById_UserFound() throws Exception {
        // Arrange
        when(userRepository.findById(1)).thenReturn(Optional.of(testUser));

        // Act
        UserDTO result = userService.getEmailById(1);

        // Assert
        assertNotNull(result);
        assertEquals("testuser@example.com", result.getEmail());
        verify(userRepository, times(1)).findById(1);
    }

    @Test
    void testGetEmailById_UserNotFound() {
        // Arrange
        when(userRepository.findById(1)).thenReturn(Optional.empty());

        // Act & Assert
        NotFoundException exception = assertThrows(NotFoundException.class, () -> {
            userService.getEmailById(1);
        });
        assertEquals("User was not found inside the DB with Id: 1", exception.getMessage());
    }

    @Test
    void testGetOneUserById_UserFound_NoPremiumUpdate() throws Exception {
        // Arrange
        testUser.setPremiumUser(true);
        testUser.setPremiumUntil(LocalDate.now().plusDays(5)); // Noch gültig
        when(userRepository.findById(1)).thenReturn(Optional.of(testUser));

        // Act
        UserDTO result = userService.getOneUserById(1);

        // Assert
        assertNotNull(result);
        assertEquals(1, result.getId());
        verify(userRepository, never()).save(any()); // Kein Premium-Update nötig
    }

    @Test
    void testGetOneUserById_UserFound_PremiumExpired() throws Exception {
        // Arrange
        testUser.setPremiumUser(true);
        testUser.setPremiumUntil(LocalDate.now().minusDays(1)); // Abgelaufen
        when(userRepository.findById(1)).thenReturn(Optional.of(testUser));
        when(userRepository.save(any(User.class))).thenReturn(testUser);

        // Act
        UserDTO result = userService.getOneUserById(1);

        // Assert
        assertFalse(result.isPremiumUser()); // Im DTO auch kein Premium mehr?
        verify(userRepository).save(testUser);
    }

    @Test
    void testGetOneUserById_NotFound() {
        // Arrange
        when(userRepository.findById(1)).thenReturn(Optional.empty());

        // Act & Assert
        NotFoundException ex = assertThrows(NotFoundException.class, () -> {
            userService.getOneUserById(1);
        });
        assertEquals("User with id 1 was not found inside the db", ex.getMessage());
    }

    @Test
    void testGetOneUserByEmail_ValidEmail_UserFound_NoPremiumUpdate() throws Exception {
    // Arrange
    testUser.setEmail("test@example.com"); // <- hinzugefügt
    testUser.setPremiumUser(true);
    testUser.setPremiumUntil(LocalDate.now().plusDays(10));
    when(userRepository.findByEmail("test@example.com")).thenReturn(testUser);

    // Act
    UserDTO result = userService.getOneUserByEmail("test@example.com");

    // Assert
    assertEquals("test@example.com", result.getEmail());
    verify(userRepository, never()).save(any());
    }


    @Test
    void testGetOneUserByEmail_PremiumExpired() throws Exception {
        // Arrange
        testUser.setPremiumUser(true);
        testUser.setPremiumUntil(LocalDate.now().minusDays(2));
        when(userRepository.findByEmail("test@example.com")).thenReturn(testUser);
        when(userRepository.save(any(User.class))).thenReturn(testUser);

        // Act
        UserDTO result = userService.getOneUserByEmail("test@example.com");

        // Assert
        assertFalse(result.isPremiumUser());
        verify(userRepository).save(testUser);
    }

    @Test
    void testGetOneUserByEmail_InvalidEmailFormat() {
        // Arrange
        String invalidEmail = "invalid@";

        // Act & Assert
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> {
            userService.getOneUserByEmail(invalidEmail);
        });
        assertEquals("Invalid email format", ex.getMessage());
    }

    // Rein defensiver Testfall, sollte im Normalbetrieb nicht vorkommen
    // Nur sinnvoll, falls Setter/Validation in Zukunft versehentlich umgangen werden
    @Test
    void testGetOneUserByEmail_EmailFieldNull() {
    // Arrange
    User user = mock(User.class);
    when(user.getEmail()).thenReturn(null);  // <-- E-Mail ist null
    when(userRepository.findByEmail("test@example.com")).thenReturn(user);

    // Act & Assert
    NotFoundException ex = assertThrows(NotFoundException.class, () -> {
        userService.getOneUserByEmail("test@example.com");
    });

    assertEquals("User with email test@example.com was not found inside the db", ex.getMessage());
    }

    @Test
    void testGetNotesById_NotesExist() throws NotFoundException {
        // Arrange
        testUser.setNotes("Some notes about the user");
        when(userRepository.findById(1)).thenReturn(Optional.of(testUser));

        // Act
        UserDTO result = userService.getNotesById(1);

        // Assert
        assertNotNull(result);
        assertEquals("Some notes about the user", result.getNotes());
        verify(userRepository, times(1)).findById(1);
    }

    @Test
    void testGetNotesById_NotesAreNull() throws NotFoundException {
        // Arrange
        testUser.setNotes(null);
        when(userRepository.findById(1)).thenReturn(Optional.of(testUser));

        // Act
        UserDTO result = userService.getNotesById(1);

        // Assert
        assertNotNull(result);
        assertNull(result.getNotes()); // Notes dürfen null sein
    }

    @Test
    void testGetNotesById_UserNotFound() {
        // Arrange
        when(userRepository.findById(99)).thenReturn(Optional.empty());

        // Act & Assert
        NotFoundException exception = assertThrows(NotFoundException.class, () -> {
            userService.getNotesById(99);
        });

        assertEquals("Users Notes was not found inside the DB with Id: 99", exception.getMessage());
        verify(userRepository, times(1)).findById(99);
    }


}
