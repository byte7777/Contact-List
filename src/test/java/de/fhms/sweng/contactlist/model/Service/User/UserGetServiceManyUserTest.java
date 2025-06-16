package de.fhms.sweng.contactlist.model.Service.User;


import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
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
public class UserGetServiceManyUserTest {
    
   
    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserGetService userService; // Deine Service-Klasse

    private List<User> testUsers;
    private UserDTO testUserDTO;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);  // Initialisiert Mocks

        testUserDTO = new UserDTO(1, "John", "Doe", "john.doe@example.com", 30);

        User user1 = new User("John", "Doe", 30, "john.doe@example.com");
        user1.setNumber("0123456789");
        user1.setBirthday("01.01.1990");

        User user2 = new User("Jane", "Doe", 28, "jane.doe@example.com");
        user2.setNumber("0123456789");
        user2.setBirthday("01.01.1990");

        testUsers = Arrays.asList(user1, user2);
    }


    @Test
    void testGetAllUsersWithFirstName_Found() throws NotFoundException {
        // Arrange
        String firstname = "John";
        when(userRepository.findAllByFirstname(firstname)).thenReturn(testUsers);

        // Act
        List<UserDTO> result = userService.getAllUsersWithFirstName(firstname);

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("John", result.get(0).getFirstname());
        verify(userRepository, times(1)).findAllByFirstname(firstname);
    }

    @Test
    void testGetAllUsersWithFirstName_NotFound() {
        // Arrange
        String firstname = "NonExistentName";
        when(userRepository.findAllByFirstname(firstname)).thenReturn(Collections.emptyList());

        // Act & Assert
        NotFoundException exception = assertThrows(NotFoundException.class, () -> {
            userService.getAllUsersWithFirstName(firstname);
        });
        assertEquals("No users found with firstname: " + firstname, exception.getMessage());
    }

    @Test
    void testGetAllUsersWithLastName_Found() throws NotFoundException {
        // Arrange
        String lastname = "Doe";
        when(userRepository.findAllByLastname(lastname)).thenReturn(testUsers);

        // Act
        List<UserDTO> result = userService.getAllUsersWithLastName(lastname);

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("Doe", result.get(0).getLastname());
        verify(userRepository, times(1)).findAllByLastname(lastname);
    }

    @Test
    void testGetAllUsersWithLastName_NotFound() {
        // Arrange
        String lastname = "NonExistentName";
        when(userRepository.findAllByLastname(lastname)).thenReturn(Collections.emptyList());

        // Act & Assert
        NotFoundException exception = assertThrows(NotFoundException.class, () -> {
            userService.getAllUsersWithLastName(lastname);
        });
        assertEquals("No users found with lastname: " + lastname, exception.getMessage());
    }

    // Neue Tests für getAllUsersWithAge, getAllUsersWithBirthday und getAllUsersWithNumber

    @Test
    void testGetAllUsersWithAge_Found() throws NotFoundException {
        // Arrange
        int age = 30;
        when(userRepository.findAllByAge(age)).thenReturn(testUsers);

        // Act
        List<UserDTO> result = userService.getAllUsersWithAge(age);

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals(30, result.get(0).getAge());
        verify(userRepository, times(1)).findAllByAge(age);
    }

    @Test
    void testGetAllUsersWithAge_NotFound() {
        // Arrange
        int age = 99; // Keine User mit diesem Alter
        when(userRepository.findAllByAge(age)).thenReturn(Collections.emptyList());

        // Act & Assert
        NotFoundException exception = assertThrows(NotFoundException.class, () -> {
            userService.getAllUsersWithAge(age);
        });
        assertEquals("No users found with the age: " + age, exception.getMessage());
    }

    @Test
    void testGetAllUsersWithNumber_Found() throws NotFoundException {
    // Arrange
    String validNumber = "0123456789";  // Gültige Telefonnummer
    when(userRepository.findAllByNumber(validNumber)).thenReturn(testUsers);

    // Act
    List<UserDTO> result = userService.getAllUsersWithNumber(validNumber);

    // Assert
    assertNotNull(result);
    assertEquals(2, result.size());
    assertEquals("0123456789", result.get(0).getNumber());
    verify(userRepository, times(1)).findAllByNumber(validNumber);
}

    @Test
    void testGetAllUsersWithNumber_InvalidNumber() {
        // Arrange
        String invalidNumber = "abc123";  // Ungültige Telefonnummer

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            userService.getAllUsersWithNumber(invalidNumber);
        });

        assertEquals("Invalid phone number format", exception.getMessage());
    }


    @Test
    void testGetAllUsersWithBirthday_Found() throws NotFoundException {
        // Arrange
        String validBirthday = "01.01.1990";  // Gültiges Geburtsdatum
        when(userRepository.findAllByBirthday(validBirthday)).thenReturn(testUsers);

        // Act
        List<UserDTO> result = userService.getAllUsersWithBrithday(validBirthday);

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("01.01.1990", result.get(0).getBirthday());
        verify(userRepository, times(1)).findAllByBirthday(validBirthday);
    }

    @Test
    void testGetAllUsersWithBirthday_InvalidBirthday() {
        // Arrange
        String invalidBirthday = "1990-01-01";  // Angenommen, dieses Format ist ungültig

        // Kein User erstellen, da das Setter evtl. Exception wirft
        // Repo-Call wird sowieso nie erreicht

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            userService.getAllUsersWithBrithday(invalidBirthday);
        });

        assertEquals("Invalid birthday format", exception.getMessage());
    }

    @Test
    void testGetAllUsersWithBirthday_NotFound() {
        // Arrange
       String birthday = "01.01.2000"; // Keine User mit diesem Geburtstag
        when(userRepository.findAllByBirthday(birthday)).thenReturn(Collections.emptyList());

        // Act & Assert
        NotFoundException exception = assertThrows(NotFoundException.class, () -> {
            userService.getAllUsersWithBrithday(birthday);
        });
        assertEquals("No users found with the age: " + birthday, exception.getMessage());
    }


    @Test
    void testGetAllUsersWithNumber_NotFound() {
        // Arrange
        String number = "0123456589"; // Keine User mit dieser Telefonnummer
        when(userRepository.findAllByNumber(number)).thenReturn(Collections.emptyList());

        // Act & Assert
        NotFoundException exception = assertThrows(NotFoundException.class, () -> {
            userService.getAllUsersWithNumber(number);
        });
        assertEquals("No users found with the number: " + number, exception.getMessage());
    }
}