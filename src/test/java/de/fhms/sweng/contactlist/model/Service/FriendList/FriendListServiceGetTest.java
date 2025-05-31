package de.fhms.sweng.contactlist.model.Service.FriendList;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;

import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.FriendList;
import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.model.Exception.FriendListNotFound;
import de.fhms.sweng.contactlist.model.Exception.NotFoundException;
import de.fhms.sweng.contactlist.model.Services.FriendListService.GetFriendListService;
import de.fhms.sweng.contactlist.outbound.UserRepository;

@SpringBootTest
@ExtendWith(MockitoExtension.class)
class FriendListServiceGetTest {
    
    @Mock
    private UserRepository userRepository;
    @InjectMocks
    private GetFriendListService friendListService;


      @Test
    void testGetOneFriendFromFriendListById_Success() throws NotFoundException {
        // IDs
        int userId = 1;
        int friendId = 2;

        // User und Freund anlegen
        User user = new User();
        user.setId(userId);

        User friend = new User();
        friend.setId(friendId);

        // FriendList vorbereiten mit dem gleichen Freund-Objekt
        FriendList friendList = new FriendList();
        friendList.add(friend);
        user.setFriendList(friendList);

        // Mocks konfigurieren
        when(userRepository.findById(userId)).thenReturn(Optional.of(user));
        when(userRepository.findById(friendId)).thenReturn(Optional.of(friend));

        // Methode aufrufen
        UserDTO result = friendListService.getOneFriendFromFriendListById(userId, friendId);

        // Ergebnis prüfen
        assertNotNull(result);
        assertEquals(friendId, result.getId());
    }

    @Test
    void testGetOneFriendFromFriendListById_NotInFriendList() {
        int userId = 1;
        int friendId = 2;

        User user = new User();
        user.setId(userId);
        user.setFriendList(new FriendList()); // Empty friend list

        User friend = new User();
        friend.setId(friendId);

        when(userRepository.findById(userId)).thenReturn(Optional.of(user));
        when(userRepository.findById(friendId)).thenReturn(Optional.of(friend));

        assertThrows(NotFoundException.class, () -> {
            friendListService.getOneFriendFromFriendListById(userId, friendId);
        });
    }

    @Test
    void testGetAllFriendsById_Success() throws NotFoundException, FriendListNotFound {
        int userId = 1;
        User user = new User();
        user.setId(userId);

        User friend1 = new User();
        friend1.setId(2);
        User friend2 = new User();
        friend2.setId(3);

        FriendList friendList = new FriendList();
        friendList.add(friend1);
        friendList.add(friend2);

        user.setFriendList(friendList);

        when(userRepository.findById(userId)).thenReturn(Optional.of(user));

        List<UserDTO> result = friendListService.getAllFriendsById(userId);

        assertEquals(2, result.size());
    }

    @Test
    void testCheckIfAreFriends_True() throws NotFoundException {
        int userId = 1;
        int friendId = 2;

        User user = new User();
        user.setId(userId);

        User friend = new User();
        friend.setId(friendId);

        FriendList userFriendList = new FriendList();
        userFriendList.add(friend);

        FriendList friendFriendList = new FriendList();
        friendFriendList.add(user);

        user.setFriendList(userFriendList);
        friend.setFriendList(friendFriendList);

        when(userRepository.findById(userId)).thenReturn(Optional.of(user));
        when(userRepository.findById(friendId)).thenReturn(Optional.of(friend));

        boolean result = friendListService.checkIfAreFriends(userId, friendId);
        assertTrue(result);
    }

    @Test
    void testCheckIfAreFriends_False() throws NotFoundException {
        int userId = 1;
        int friendId = 2;

        User user = new User();
        user.setId(userId);
        user.setFriendList(new FriendList());

        User friend = new User();
        friend.setId(friendId);
        friend.setFriendList(new FriendList());

        when(userRepository.findById(userId)).thenReturn(Optional.of(user));
        when(userRepository.findById(friendId)).thenReturn(Optional.of(friend));

        boolean result = friendListService.checkIfAreFriends(userId, friendId);
        assertFalse(result);
    }

    @Test
    void testFindAllFriendsWithName_MatchesFirstName() throws NotFoundException {
        int userId = 1;
        String searchFirstname = "Anna";

        User user = new User();
        user.setId(userId);

        User friend = new User();
        friend.setId(2);
        friend.setFirstname("Anna-Marie");

        FriendList friendList = new FriendList();
        friendList.add(friend);

        user.setFriendList(friendList);

        when(userRepository.findById(userId)).thenReturn(Optional.of(user));

        List<UserDTO> result = friendListService.findAllFriendsWithName(userId, searchFirstname, null);
        assertEquals(1, result.size());
    }

    @Test
    void testFindAllFriendsWithName_NoMatches() throws NotFoundException {
        int userId = 1;
        String searchFirstname = "Xyz";

        User user = new User();
        user.setId(userId);

        User friend = new User();
        friend.setId(2);
        friend.setFirstname("Anna");

        FriendList friendList = new FriendList();
        friendList.add(friend);

        user.setFriendList(friendList);

        when(userRepository.findById(userId)).thenReturn(Optional.of(user));

        List<UserDTO> result = friendListService.findAllFriendsWithName(userId, searchFirstname, null);
        assertTrue(result.isEmpty());
    }
}
