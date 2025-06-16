package de.fhms.sweng.contactlist.model.Service.User;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static org.mockito.ArgumentMatchers.any;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.spy;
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
class UserServiceGetIntegrationTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserGetService userService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    // 1. Happy Path – Premium nicht abgelaufen
    @Test
    void getOneUserById_shouldReturnUser_whenUserExistsAndPremiumIsValid() {
        User user = new User();
        user.setId(1);
        user.setEmail("alice@example.com");
        user.setPremiumUser(true);
        user.setPremiumUntil(LocalDate.now().plusDays(5));

        when(userRepository.findById(1)).thenReturn(Optional.of(user));

        // Annahme: createUserDTO gibt einfach eine DTO mit Email + Premium zurück
        UserDTO dto = new UserDTO();
        dto.setEmail("alice@example.com");
        dto.setPremiumUser(true);

        // UserService spionieren, um createUserDTO zu überschreiben
        UserGetService spy = spy(userService);
        doReturn(dto).when(spy).createUserDTO(any());

        UserDTO result = spy.getOneUserById(1);

        assertEquals("alice@example.com", result.getEmail());
        assertTrue(result.isPremiumUser());
        verify(userRepository, never()).save(any()); // kein Save nötig
    }

    // 2. Premium ist abgelaufen → zurücksetzen + speichern
    @Test
    void getOneUserById_shouldResetPremium_whenPremiumExpired() {
        User user = new User();
        user.setId(2);
        user.setEmail("bob@example.com");
        user.setPremiumUser(true);
        user.setPremiumUntil(LocalDate.now().minusDays(1));

        when(userRepository.findById(2)).thenReturn(Optional.of(user));
        when(userRepository.save(any())).thenAnswer(i -> i.getArgument(0));

        UserDTO dto = new UserDTO();
        dto.setEmail("bob@example.com");
        dto.setPremiumUser(false);

        UserGetService spy;
        spy = spy(userService);
        doReturn(dto).when(spy).createUserDTO(any());

        UserDTO result = spy.getOneUserById(2);

        assertEquals("bob@example.com", result.getEmail());
        assertFalse(result.isPremiumUser());
        verify(userRepository).save(user); // speichern MUSS erfolgen
    }

    // 3. User existiert nicht → NotFoundException
    @Test
    void getOneUserById_shouldThrowNotFoundException_whenUserNotFound() {
        when(userRepository.findById(99)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> userService.getOneUserById(99));
    }

    // 4. premiumUntil == null → kein Zurücksetzen
    @Test
    void getOneUserById_shouldNotResetPremium_whenPremiumUntilIsNull() {
        User user = new User();
        user.setId(3);
        user.setEmail("charlie@example.com");
        user.setPremiumUser(true);
        user.setPremiumUntil(null); // kein Datum gesetzt

        when(userRepository.findById(3)).thenReturn(Optional.of(user));

        UserDTO dto = new UserDTO();
        dto.setEmail("charlie@example.com");
        dto.setPremiumUser(true);

        UserGetService spy = spy(userService);
        doReturn(dto).when(spy).createUserDTO(any());

        UserDTO result = spy.getOneUserById(3);

        assertTrue(result.isPremiumUser());
        verify(userRepository, never()).save(any());
    }

    // 5. createUserDTO() wirft eine Exception (optional)
    @Test
    void getOneUserById_shouldThrowException_whenCreateUserDTOfails() {
        User user = new User();
        user.setId(4);
        user.setEmail("david@example.com");

        when(userRepository.findById(4)).thenReturn(Optional.of(user));

        UserGetService spy = spy(userService);
        doThrow(new RuntimeException("Conversion failed")).when(spy).createUserDTO(any());

        RuntimeException thrown = assertThrows(RuntimeException.class, () -> spy.getOneUserById(4));
        assertEquals("Conversion failed", thrown.getMessage());
    }

    @Test
    void getAllUsersWithFirstName_returnsUserList_whenUsersExist() throws NotFoundException {
    // Arrange
    String firstname = "Alice";
    User user = new User();
    user.setFirstname(firstname);
    user.setEmail("alice@example.com");
    List<User> users = List.of(user);

    when(userRepository.findAllByFirstname(firstname)).thenReturn(users);

    // Act
    List<UserDTO> result = userService.getAllUsersWithFirstName(firstname);

    // Assert
    assertNotNull(result);
    assertEquals(1, result.size());
    assertEquals("alice@example.com", result.get(0).getEmail());
}

@Test
void getAllUsersWithFirstName_throwsNotFoundException_whenNoUsersFound() {
    // Arrange
    String firstname = "Unknown";
    when(userRepository.findAllByFirstname(firstname)).thenReturn(Collections.emptyList());

    // Act & Assert
    assertThrows(NotFoundException.class, () -> userService.getAllUsersWithFirstName(firstname));
}

@Test
void getAllUsersWithLastName_returnsUserList_whenUsersExist() throws NotFoundException {
    // Arrange
    String lastname = "Smith";
    User user = new User();
    user.setLastname(lastname);
    user.setEmail("bob@example.com");
    List<User> users = List.of(user);

    when(userRepository.findAllByLastname(lastname)).thenReturn(users);

    // Act
    List<UserDTO> result = userService.getAllUsersWithLastName(lastname);

    // Assert
    assertNotNull(result);
    assertEquals(1, result.size());
    assertEquals("bob@example.com", result.get(0).getEmail());
}

@Test
void getAllUsersWithLastName_throwsNotFoundException_whenNoUsersFound() {
    // Arrange
    String lastname = "Unknown";
    when(userRepository.findAllByLastname(lastname)).thenReturn(Collections.emptyList());

    // Act & Assert
    assertThrows(NotFoundException.class, () -> userService.getAllUsersWithLastName(lastname));
}

}
