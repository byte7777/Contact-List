package de.fhms.sweng.contactlist.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.MockitoAnnotations;

import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.EventPublisher.EventPublisher;
import de.fhms.sweng.contactlist.model.Exception.NotFoundException;
import de.fhms.sweng.contactlist.model.Exception.NotUpdatedExpetion;
import de.fhms.sweng.contactlist.model.Services.UserServices.UserUpdateService;
import de.fhms.sweng.contactlist.outbound.UserRepository;

public class UserUpdateServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private EventPublisher eventPublisher;

    @InjectMocks
    private UserUpdateService userService; // Deine Service-Klasse

    private User testUser;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);  // Initialisiert Mocks

        // Erstelle ein Testobjekt User
        testUser = new User("John", "Doe", 30, "john.doe@example.com");
    }

    @Test
    void testUpdateFirstNameById_Success() throws NotUpdatedExpetion {
        // Arrange
        String newFirstName = "Jack";
        when(userRepository.findById(1)).thenReturn(java.util.Optional.of(testUser));
        when(userRepository.save(testUser)).thenReturn(testUser);

        // Act
        UserDTO updatedUser = userService.updateFirstNameById(1, newFirstName);

        // Assert
        assertNotNull(updatedUser);
        assertEquals("Jack", updatedUser.getFirstname());
        verify(userRepository, times(1)).save(testUser);
      //  verify(eventPublisher, times(1)).publish(eq("User"), eq(testUser.getId()), eq(EventType.USER_UPDATE_FIRSTNAME), any());
    } //TODO

    @Test
    void testUpdateFirstNameById_SameName() {
        // Arrange
        String newFirstName = "John"; // Der gleiche Name wie der alte
        when(userRepository.findById(1)).thenReturn(java.util.Optional.of(testUser));

        // Act & Assert
        NotUpdatedExpetion exception = assertThrows(NotUpdatedExpetion.class, () -> {
            userService.updateFirstNameById(1, newFirstName);
        });
        assertEquals("New User firstname is not allowed to be the same as the old firstname", exception.getMessage());
    }

    @Test
    void testUpdateFirstNameById_NotFound() {
        // Arrange
        String newFirstName = "Jack";
        when(userRepository.findById(1)).thenReturn(java.util.Optional.empty()); // Benutzer existiert nicht

        // Act & Assert
        NotFoundException exception = assertThrows(NotFoundException.class, () -> {
            userService.updateFirstNameById(1, newFirstName);
        });
        assertEquals("Users Notes was not found inside the DB with Id: 1", exception.getMessage());
    }

    @Test
    void testUpdateLastNameById_Success() throws NotUpdatedExpetion {
        // Arrange
        String newLastName = "Smith";
        when(userRepository.findById(1)).thenReturn(java.util.Optional.of(testUser));
        when(userRepository.save(testUser)).thenReturn(testUser);

        // Act
        UserDTO updatedUser = userService.updateLastNameById(1, newLastName);

        // Assert
        assertNotNull(updatedUser);
        assertEquals("Smith", updatedUser.getLastname());
        verify(userRepository, times(1)).save(testUser);
        //verify(eventPublisher, times(1)).publish(eq("User"), eq(testUser.getId()), eq(EventType.USER_UPDATE_LASTNAME), any());
    } //TODO

    @Test
    void testUpdateLastNameById_SameName() {
        // Arrange
        String newLastName = "Doe"; // Der gleiche Name wie der alte
        when(userRepository.findById(1)).thenReturn(java.util.Optional.of(testUser));

        // Act & Assert
        NotUpdatedExpetion exception = assertThrows(NotUpdatedExpetion.class, () -> {
            userService.updateLastNameById(1, newLastName);
        });
        assertEquals("New lastname is not allowed to be the same as the old lastname", exception.getMessage());
    }

    @Test
    void testUpdateLastNameById_NotFound() {
        // Arrange
        String newLastName = "Smith";
        when(userRepository.findById(1)).thenReturn(java.util.Optional.empty()); // Benutzer existiert nicht

        // Act & Assert
        NotFoundException exception = assertThrows(NotFoundException.class, () -> {
            userService.updateLastNameById(1, newLastName);
        });
        assertEquals("User was not found in the DB with ID: 1", exception.getMessage());
    }
}

