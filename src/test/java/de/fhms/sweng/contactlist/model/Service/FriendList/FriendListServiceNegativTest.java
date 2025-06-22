package de.fhms.sweng.contactlist.model.Service.FriendList;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.when;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;

import de.fhms.sweng.contactlist.inbound.dto.FriendListDTO;
import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.Exception.AlreadyInFriendListException;
import de.fhms.sweng.contactlist.model.Exception.NotFoundException;
import de.fhms.sweng.contactlist.model.FriendList;
import de.fhms.sweng.contactlist.model.Services.FriendListService.ManageFriendListService;
import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.outbound.FriendListRepository;
import de.fhms.sweng.contactlist.outbound.UserRepository;

@SpringBootTest
@ExtendWith(MockitoExtension.class)
public class FriendListServiceNegativTest {

    @InjectMocks
    private ManageFriendListService userService;

    @Mock
    private UserRepository userRepository;

    @Mock
    private FriendListRepository friendListRepository;

    private User testUser;
    private FriendList testFriendList;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        testUser = new User("John", "Doe", 30, "john@example.com");
        testUser.setId(1);

        testFriendList = new FriendList();
        testUser.setFriendList(testFriendList);
    }

    // ========== addUserToFriendListFromId ==========

    @Test
    void testAddUserToFriendListFromId_NullFriend_ThrowsException() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () ->
                userService.addUserToFriendListFromId(1, null)
        );
        assertEquals("newFriend is null", ex.getMessage());
    }

    @Test
    void testAddUserToFriendListFromId_UserNotFound_ThrowsException() {
        when(userRepository.findById(1)).thenReturn(Optional.empty());
        UserDTO friendDTO = new UserDTO(2, "Jane", "Doe", "jane@example.com", 25);

        NotFoundException ex = assertThrows(NotFoundException.class, () ->
                userService.addUserToFriendListFromId(1, friendDTO)
        );
        assertEquals("User with id 1 was not found inside the DB", ex.getMessage());
    }

    @Test
    void testAddUserToFriendListFromId_AlreadyInFriendList_ThrowsException() {
        User friend = new User("Jane", "Doe", 25, "jane@example.com");
        friend.setId(2);
        friend.setFriendList(new FriendList()); // <<< Ohne das: NPE bei .add(user)

        testFriendList.add(friend);
        testUser.setFriendList(testFriendList);

        assertNotNull(friend.getFriendList(), "FriendList von 'friend' ist null!");
        assertNotNull(testUser.getFriendList(), "FriendList von 'testUser' ist null!");

        when(userRepository.findById(1)).thenReturn(Optional.of(testUser));

        UserDTO friendDTO = new UserDTO(2, "Jane", "Doe", "jane@example.com", 25);
        friendDTO.setFriendListDTO(new FriendListDTO());

        AlreadyInFriendListException ex = assertThrows(AlreadyInFriendListException.class, () ->
                userService.addUserToFriendListFromId(1, friendDTO)
        );
        assertEquals("User is already in the friend list.", ex.getMessage());
    }


    // ========== deleteUserFromFriendListFromId ==========

     @Test //TODO FIX TEST !!
    void testDeleteUserFromFriendListFromId_NullFriend_ThrowsException() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () ->
                userService.deleteUserFromFriendListFromId(1, null)
        );
        assertEquals("oldFriend is null", ex.getMessage());
    } 

 @Test
    void testDeleteUserFromFriendListFromId_UserNotInList_ThrowsException() {
        // User 1 (Testuser) anlegen
        User testUser = new User();
        testUser.setId(1);
        testUser.setFirstname("John");
        testUser.setLastname("Doe");
        testUser.setEmail("john@example.com");
        testUser.setAge(30);

        // User 2 (alter Freund) anlegen
        User oldFriend = new User();
        oldFriend.setId(2);
        oldFriend.setFirstname("Jane");
        oldFriend.setLastname("Doe");
        oldFriend.setEmail("jane@example.com");
        oldFriend.setAge(25);

        // Leere Freundeslisten erstellen und setzen
        FriendList testFriendList = new FriendList();
        testUser.setFriendList(testFriendList);

        FriendList oldFriendList = new FriendList();
        oldFriend.setFriendList(oldFriendList);

        // Mock-Setup für beide User
        when(userRepository.findById(1)).thenReturn(Optional.of(testUser));
        when(userRepository.findById(2)).thenReturn(Optional.of(oldFriend));

        UserDTO friendDTO = new UserDTO(2, "Jane", "Doe", "jane@example.com", 25);

        AlreadyInFriendListException ex = assertThrows(AlreadyInFriendListException.class, () ->
                userService.deleteUserFromFriendListFromId(1, friendDTO)
        );
        assertEquals("User is not in the friend list.", ex.getMessage());
    }


}
