package de.fhms.sweng.contactlist;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import de.fhms.sweng.contactlist.model.ExceptionModel.NotFoundException;
import de.fhms.sweng.contactlist.model.Services.UserServices.UserService;



//TO DO DIESE KLASSE MACHT KEIN SINN WEIL FALSCH AUFGERUFEN WIRD!!




public class UserServiceTest {

    @Mock
    private UserService userService; // Wir mocken den UserService

    @InjectMocks
    private UserService yourClass; // <-- ersetze YourClass durch die Klasse, in der deine getFullnameById Methode ist

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetFullnameById_success() throws Exception {
        // Arrange
        int userId = 1;
        when(userService.getFirstNameById(userId)).thenReturn("Max ");
        when(userService.getLastNameById(userId)).thenReturn("Mustermann");

        // Act
        String fullName = yourClass.getFullnameById(userId);

        // Assert
        assertEquals("Max Mustermann", fullName);
    }

    @Test
    void testGetFullnameById_notFound() throws NotFoundException, Exception {
        // Arrange
        int userId = 2;
        when(userService.getFirstNameById(userId)).thenThrow(new NotFoundException("Firstname not found"));

        // Act & Assert
        NotFoundException thrown = assertThrows(NotFoundException.class, () -> {
            yourClass.getFullnameById(userId);
        });

        assertEquals("User does not have a Fristname or lastname", thrown.getMessage());
    }

    @Test
    void testGetFullnameById_unknownError() throws NotFoundException, Exception {
        // Arrange
        int userId = 3;
        when(userService.getFirstNameById(userId)).thenThrow(new RuntimeException("Database down"));

        // Act & Assert
        Exception thrown = assertThrows(Exception.class, () -> {
            yourClass.getFullnameById(userId);
        });

        assertEquals("Unknown Error while fetching the fullname of the User", thrown.getMessage());
    }
}
