package de.fhms.sweng.contactlist.model;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.MockitoAnnotations;
import org.springframework.boot.test.context.SpringBootTest;

import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.Services.UserServices.UserGetService;
import de.fhms.sweng.contactlist.outbound.UserRepository;

@SpringBootTest
public class UserGetServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserGetService userService; // Deine Service-Klasse, die die Methode getEmailById enthält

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

    /* @Test
    void testGetEmailById_UserNotFound() {
        // Arrange
        when(userRepository.findById(1)).thenReturn(Optional.empty());

        // Act & Assert
        NotFoundException exception = assertThrows(NotFoundException.class, () -> {
            userService.getEmailById(1);
        });
        assertEquals("User was not found inside the DB with Id: 1", exception.getMessage());
    }*/

   /*  @Test //TODO ?? geht nicht warum?
    void testGetEmailById_EmailNotFound() {
     // Arrange
    testUser.setEmail(null); // Direkt auf das Feld zugreifen
    when(userRepository.findById(1)).thenReturn(Optional.of(testUser));

    // Act & Assert
    IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
        userService.getEmailById(1);
    });
    assertEquals("Illegal E-Mail: null", exception.getMessage());
    }*/

}
