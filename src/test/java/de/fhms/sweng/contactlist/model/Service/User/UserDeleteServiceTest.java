package de.fhms.sweng.contactlist.model.Service.User;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isNull;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.MockitoAnnotations;
import org.springframework.boot.test.context.SpringBootTest;

import de.fhms.sweng.contactlist.model.FriendList;
import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.model.EventPublisher.EventPublisher;
import de.fhms.sweng.contactlist.model.EventPublisher.EventType;
import de.fhms.sweng.contactlist.model.EventPublisher.Outbox.OutboxEventService;
import de.fhms.sweng.contactlist.model.Exception.NotFoundException;
import de.fhms.sweng.contactlist.model.Services.UserServices.UserDeleteService;
import de.fhms.sweng.contactlist.outbound.FriendListRepository;
import de.fhms.sweng.contactlist.outbound.UserRepository;

@SpringBootTest
public class UserDeleteServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private FriendListRepository friendListRepo;

   @Mock
    private OutboxEventService eventPublisher;

    @InjectMocks
    private UserDeleteService userService; // Deine Service-Klasse

    private User testUser;
    private FriendList testFriendList;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);  // Initialisiert Mocks

        // Erstelle ein Testobjekt User
        testUser = new User("John", "Doe", 30, "john.doe@example.com");

        // Erstelle ein Testobjekt FriendList
        testFriendList = new FriendList();
        testFriendList.setFriendList(new ArrayList<>(Arrays.asList(testUser)));
    }

        @Test
        void testDeleteUserById_Found() throws NotFoundException {
        // Arrange
        int userId = 1;

        when(userRepository.existsById(userId)).thenReturn(true);
        doNothing().when(userRepository).deleteById(userId);
        when(friendListRepo.findAll()).thenReturn(Collections.singletonList(testFriendList));
        when(friendListRepo.save(any(FriendList.class))).thenReturn(testFriendList);
       // doNothing().when(eventPublisher).publish(eq("User"), eq(userId), eq(EventType.USER_DELETED), isNull());


        // Act
        userService.deleteUserById(userId);

        // Assert
        verify(userRepository, times(1)).deleteById(userId);
        verify(friendListRepo, times(1)).save(any(FriendList.class));
      //  verify(eventPublisher, times(1)).publish(eq("User"), eq(userId), eq(EventType.USER_DELETED), isNull());
    }  

    @Test
    void testDeleteUserById_NotFound() {
        // Arrange
        int userId = 1;
        when(userRepository.existsById(userId)).thenReturn(false); // Benutzer existiert nicht

        // Act & Assert
        NotFoundException exception = assertThrows(NotFoundException.class, () -> {
            userService.deleteUserById(userId);
        });
        assertEquals("User was not found inside the DB", exception.getMessage());
    }

    @Test
    void testDeleteUserByEmail_Found() {
        // Arrange
        String email = "john.doe@example.com";
        when(userRepository.existsByEmail(email)).thenReturn(true); // Benutzer existiert
        when(userRepository.findByEmail(email)).thenReturn(testUser);
        doNothing().when(userRepository).deleteByEmail(email);
        when(friendListRepo.findAll()).thenReturn(Collections.singletonList(testFriendList));
        when(friendListRepo.save(any(FriendList.class))).thenReturn(testFriendList);


        // Act
        userService.deleteUserByEmail(email);

        // Assert
        verify(userRepository, times(1)).deleteByEmail(email);
        verify(friendListRepo, times(1)).save(any(FriendList.class));
       // verify(eventPublisher, times(1)).publish(eq("User"), eq(testUser.getId()), eq(EventType.USER_DELETED), eq(null));
    }  //TODO

    @Test
    void testDeleteUserByEmail_NotFound() {
        // Arrange
        String email = "nonexistent@example.com";
        when(userRepository.existsByEmail(email)).thenReturn(false); // Benutzer existiert nicht

        // Act & Assert
        NotFoundException exception = assertThrows(NotFoundException.class, () -> {
            userService.deleteUserByEmail(email);
        });
        assertEquals("User was not found inside the DB", exception.getMessage());
    }

    @Test
    void testDeleteUserByEmail_IllegalArgument() {
        // Arrange
        String email = null; // Ungültige E-Mail

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            userService.deleteUserByEmail(email);
        });
        assertEquals("email can not be empty", exception.getMessage());
    }
}
