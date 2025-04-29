package de.fhms.sweng.contactlist;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;
import org.springframework.boot.test.context.SpringBootTest;

import de.fhms.sweng.contactlist.model.FriendList;
import de.fhms.sweng.contactlist.model.User;

@SpringBootTest
class ContactlistAlicationTests {

	private FriendList friendList;
    private User user1;
	private User user2;


    @BeforeEach
    void setUp() {
        friendList = new FriendList();
    //    user1 = new User("Alice", null, 18);
      //  user2 = new User("Bob", null, 24);
    }

    @Test
    void testAddFriend() throws Exception {
        friendList.addFriend(user1);
        assertTrue(friendList.getFriendList().contains(user1));
    }

    @Test
    void testRemoveFriend() throws Exception {
        friendList.addFriend(user1);
        friendList.removeFriend(user1);
        assertFalse(friendList.getFriendList().contains(user1));
    }

    @Test
    void testAddNullFriendThrowsException() {
        Exception exception = assertThrows(Exception.class, () -> friendList.addFriend(null));
        assertEquals("Not found friend", exception.getMessage());
    }

    @Test
    void testRemoveNullFriendThrowsException() {
        Exception exception = assertThrows(Exception.class, () -> friendList.removeFriend(null));
        assertEquals("Not found friend", exception.getMessage());
    }
	@Test
	void contextLoads() {
	}

}
