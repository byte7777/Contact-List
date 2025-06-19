package de.fhms.sweng.contactlist.model.Service.FriendList;


import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static org.mockito.ArgumentMatchers.any;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;

import de.fhms.sweng.contactlist.inbound.dto.FriendListDTO;
import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.FriendList;
import de.fhms.sweng.contactlist.model.Services.FriendListService.ManageFriendListService;
import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.outbound.FriendListRepository;
import de.fhms.sweng.contactlist.outbound.UserRepository;

@SpringBootTest
@ExtendWith(MockitoExtension.class)
public class FriendListServicePostiveTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private FriendListRepository friendListRepository;

    @InjectMocks
    private ManageFriendListService friendListService;

    private User user;
    private User friend;
    private UserDTO friendDTO;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        user = new User("User", "One", 25, "user1@example.com");
        user.setId(1);
        user.setFriendList(new FriendList());

        friend = new User("Friend", "Two", 30, "friend@example.com");
        friend.setId(2);
        friend.setFriendList(new FriendList());

        friendDTO = new UserDTO(2, "Friend", "Two", "friend@example.com", 30);
    }

    // --- Add single friend ---

    @Test
    void testAddUserToFriendListFromId_Success() throws Exception {
        // Arrange
        int userId = 1;

        // Erstelle User
        User user = new User("John", "Doe", 30, "john.doe@example.com");
        user.setId(userId);
        user.setFriendList(new FriendList());

        // FriendDTO ohne FriendListDTO 
        UserDTO friendDTO = new UserDTO(2, "Jane", "Doe", "jane.doe@example.com", 28);
        friendDTO.setFriendListDTO(new FriendListDTO());

        when(userRepository.findById(userId)).thenReturn(Optional.of(user));
        when(friendListRepository.save(any(FriendList.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        FriendListDTO result = friendListService.addUserToFriendListFromId(userId, friendDTO);

        // Assert
        assertNotNull(result);
        assertEquals(1, result.getFriends().size());
        assertEquals("jane.doe@example.com", result.getFriends().get(0).getEmail());

        verify(friendListRepository, times(2)).save(any(FriendList.class)); // beide Richtungen
    }



  
 /*  @Test //TODO fix 
    void testDeleteUserFromFriendListFromId_Success() throws Exception {
        // Arrange
        int userId = 1;
        int oldFriendId = 2;

        // UserDTO des Freundes, der entfernt werden soll
        UserDTO oldFriendDTO = new UserDTO(oldFriendId, "Jane", "Doe", "jane@example.com", 25);

        // Entitäten
        User user = new User("John", "Doe", 30, "john@example.com");
        user.setId(userId);
        User oldFriend = new User("Jane", "Doe", 25, "jane@example.com");
        oldFriend.setId(oldFriendId);

        // Gegenseitig in die Freundeslisten einfügen
        FriendList userFriendList = new FriendList();
        FriendList oldFriendList = new FriendList();
        user.setFriendList(userFriendList);
        oldFriend.setFriendList(oldFriendList);

        userFriendList.add(oldFriend);
        oldFriendList.add(user);

        // Mocking der Repositories
        when(userRepository.findById(userId)).thenReturn(Optional.of(user));
        when(userRepository.findById(oldFriendId)).thenReturn(Optional.of(oldFriend));

        // Act
        friendListService.deleteUserFromFriendListFromId(userId, oldFriendDTO);

        // Assert: Beide FriendLists müssen gespeichert werden
        verify(friendListRepository, times(1)).save(userFriendList);
        verify(friendListRepository, times(1)).save(oldFriendList);
    } */


    @Test
    void testAddManyUserToFriendListFromId_Success() throws Exception {
        // Arrange
        int userId = 1;
        UserDTO friend1DTO = new UserDTO(2, "Jane", "Doe", "jane@example.com", 25);
        UserDTO friend2DTO = new UserDTO(3, "Mark", "Smith", "mark@example.com", 27);

        User friend1 = new User("Jane", "Doe", 25, "jane@example.com");
        friend1.setId(2);
        User friend2 = new User("Mark", "Smith", 27, "mark@example.com");
        friend2.setId(3);

        List<UserDTO> friendsDTO = List.of(friend1DTO, friend2DTO);
        List<User> friends = List.of(friend1, friend2);

        FriendList friendList = new FriendList();

        User user = new User("John", "Doe", 30, "john@example.com");
        user.setId(userId);
        user.setFriendList(friendList);

        when(userRepository.findById(userId)).thenReturn(Optional.of(user));
        when(friendListRepository.save(any(FriendList.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        FriendListDTO result = friendListService.addManyUserToFriendListFromId(userId, friendsDTO);

        // Assert
        assertNotNull(result);
        assertEquals(2, result.getFriends().size());
        verify(friendListRepository, times(1)).save(any(FriendList.class));
    }

    @Test
    void testDeleteManyUserFromFriendListFromId_Success() throws Exception {
        // Arrange
        int userId = 1;
        UserDTO friend1DTO = new UserDTO(2, "Jane", "Doe", "jane@example.com", 25);
        UserDTO friend2DTO = new UserDTO(3, "Mark", "Smith", "mark@example.com", 27);

        User friend1 = new User("Jane", "Doe", 25, "jane@example.com");
        friend1.setId(2);
        User friend2 = new User("Mark", "Smith", 27, "mark@example.com");
        friend2.setId(3);

        FriendList friendList = new FriendList();
        friendList.add(friend1);
        friendList.add(friend2);

        User user = new User("John", "Doe", 30, "john@example.com");
        user.setId(userId);
        user.setFriendList(friendList);

        List<UserDTO> friendsDTO = List.of(friend1DTO, friend2DTO);

        when(userRepository.findById(userId)).thenReturn(Optional.of(user));

        // Act
        friendListService.deleteManyUserFromFriendListFromId(userId, friendsDTO);

        // Assert
        verify(friendListRepository, times(1)).save(friendList);
        assertTrue(friendList.getFriendList().isEmpty());
    }

    
}



