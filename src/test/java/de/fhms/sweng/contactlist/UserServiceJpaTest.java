package de.fhms.sweng.contactlist;

import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.model.ExceptionModel.NotFoundException;
import de.fhms.sweng.contactlist.model.ExceptionModel.UserAlreadyExisits;
import de.fhms.sweng.contactlist.model.Services.UserService;
import de.fhms.sweng.contactlist.outbound.UserRepository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;
import org.springframework.data.domain.Example;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@Import(UserService.class) // damit der echte Service mit reingezogen wird
public class UserServiceJpaTest {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserService userService;

    @Test
    public void testSaveUser_SuccessfullyPersistsUser() throws NotFoundException, UserAlreadyExisits {
        User user = new User();
        user.setFirstname("max");
        user.setEmail("max@example.com");

        userService.saveUser(user);
        System.out.println("User wurde gespeichert");

        // Überprüfen, ob der User in der Datenbank ist
        boolean exists = userRepository.exists(Example.of(user));
        assertTrue(exists);
    }

    @Test
    public void testSaveUser_UserAlreadyExists_ThrowsException() throws NotFoundException, UserAlreadyExisits {
        User user = new User();
        user.setFirstname("max");
        user.setEmail("max@example.com");

        userService.saveUser(user);

        // Versuch denselben User nochmal zu speichern
        assertThrows(UserAlreadyExisits.class, () -> userService.saveUser(user));
    }

    @Test
    public void testSaveUser_NullUser_ThrowsNotFoundException() {
        assertThrows(NotFoundException.class, () -> userService.saveUser(null));
    }


@Test
public void testsaveUser_NullUser() throws UserAlreadyExisits {
    System.err.println("test");
    try {
        userService.saveUser(null);
    } catch (NotFoundException e) {
        System.out.println("NotFoundException wurde geworfen");
    }
}
    
}
