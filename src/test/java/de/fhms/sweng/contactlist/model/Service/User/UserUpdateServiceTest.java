package de.fhms.sweng.contactlist.model.Service.User;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;

import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.EventPublisher.EventType;
import de.fhms.sweng.contactlist.model.EventPublisher.Outbox.OutboxEventService;
import de.fhms.sweng.contactlist.model.Exception.NotFoundException;
import de.fhms.sweng.contactlist.model.Exception.NotUpdatedExpetion;
import de.fhms.sweng.contactlist.model.Services.UserServices.UserUpdateService;
import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.outbound.UserRepository;

@ExtendWith(MockitoExtension.class)
public class UserUpdateServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private OutboxEventService eventPublisher;

    @InjectMocks
    private UserUpdateService userService; // Deine Service-Klasse

    private User testUser;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);  // Initialisiert Mocks

        // Erstelle ein Testobjekt User
        testUser = new User("John", "Doe", 30, "john.doe@example.com");
        testUser.setId(1);
        testUser.setBirthday("01.01.1990");
        testUser.setNumber("0123456789");
        testUser.setNotes("Old notes");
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
    } 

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

    @Test
    void testUpdateAgeById_Success() throws NotUpdatedExpetion {
        when(userRepository.findById(1)).thenReturn(Optional.of(testUser));

        UserDTO result = userService.updateAgeById(1, 31);

        assertEquals(31, result.getAge());
        verify(userRepository).save(any());
        verify(eventPublisher).publish(eq(1), eq(EventType.USER_UPDATED), any());
    }

    @Test
    void testUpdateAgeById_NoChange() {
        when(userRepository.findById(1)).thenReturn(Optional.of(testUser));
        assertThrows(NotUpdatedExpetion.class, () -> userService.updateAgeById(1, 30));
    }

    @Test
    void testUpdateBirthdayById_Success() throws NotUpdatedExpetion {
        when(userRepository.findById(1)).thenReturn(Optional.of(testUser));
        UserDTO result = userService.updateBirthdayById(1, "02.02.1991");
        assertEquals("02.02.1991", result.getBirthday());
        verify(eventPublisher).publish(eq(1), eq(EventType.USER_UPDATED), any());
    }

    @Test
    void testUpdateBirthdayById_NoChange() {
        when(userRepository.findById(1)).thenReturn(Optional.of(testUser));
        assertThrows(NotUpdatedExpetion.class, () -> userService.updateBirthdayById(1, "01.01.1990"));
    }

    @Test
    void testUpdateNumberById_Success() throws NotUpdatedExpetion {
        when(userRepository.findById(1)).thenReturn(Optional.of(testUser));
        UserDTO result = userService.updateNumberById(1, "0987654321");
        assertEquals("0987654321", result.getNumber());
    }

    @Test
    void testUpdateNumberById_NoChange() {
        when(userRepository.findById(1)).thenReturn(Optional.of(testUser));
        assertThrows(NotUpdatedExpetion.class, () -> userService.updateNumberById(1, "0123456789"));
    }

    @Test
    void testUpdateEmailById_Success() throws NotUpdatedExpetion {
        when(userRepository.findById(1)).thenReturn(Optional.of(testUser));
        UserDTO result = userService.updateEmailById(1, "new@example.com");
        assertEquals("new@example.com", result.getEmail());
    }

    @Test
    void testUpdateNotesById_Success() throws Exception {
        when(userRepository.findById(1)).thenReturn(Optional.of(testUser));
        UserDTO result = userService.updateNotesById(1, "New notes");
        assertEquals("New notes", result.getNotes());
    }
}

