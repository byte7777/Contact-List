    package de.fhms.sweng.contactlist.model.Service.User;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;

import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.EventPublisher.EventType;
import de.fhms.sweng.contactlist.model.EventPublisher.Outbox.OutboxEventService;
import de.fhms.sweng.contactlist.model.Exception.NotFoundException;
import de.fhms.sweng.contactlist.model.Exception.NotUpdatedExpetion;
import de.fhms.sweng.contactlist.model.Services.UserServices.UserUpdateService;
import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.outbound.UserRepository;

@ExtendWith(MockitoExtension.class)
public class UserUpdateServcieTest2 {

    @Mock
    private UserRepository userRepository;

    @Mock
    private OutboxEventService eventPublisher;

    @InjectMocks
    private UserUpdateService userService; // Deine Service-Klasse

    private User testUser;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);  // Initialisiert Mocks

        // Erstelle ein Testobjekt User
        testUser = new User("John", "Doe", 30, "john.doe@example.com");
        testUser.setId(1);
        testUser.setBirthday("01.01.1990");
        testUser.setNumber("0123456789");
        testUser.setNotes("Old notes");
    }
        
    @Test
    void testUpdateAge_Success() throws Exception {
        testUser.setId(1);
        testUser.setAge(25);

        when(userRepository.findById(1)).thenReturn(Optional.of(testUser));
        when(userRepository.save(any())).thenReturn(testUser);

        UserDTO result = userService.updateAgeById(1, 30);

        assertEquals(30, result.getAge());
        verify(eventPublisher).publish(eq(1), eq(EventType.USER_UPDATED), any());
    }

    @Test
    void testUpdateAge_SameAge() {
        testUser.setId(1);
        testUser.setAge(25);

        when(userRepository.findById(1)).thenReturn(Optional.of(testUser));

        assertThrows(NotUpdatedExpetion.class, () -> userService.updateAgeById(1, 25));
    }

    @Test
    void testUpdateAge_UserNotFound() {
        when(userRepository.findById(1)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> userService.updateAgeById(1, 30));
    }

    @Test
    void testUpdateBirthday_Success() throws Exception {
        testUser.setId(1);
        testUser.setBirthday("01.01.1990");

        when(userRepository.findById(1)).thenReturn(Optional.of(testUser));
        when(userRepository.save(any())).thenReturn(testUser);

        UserDTO result = userService.updateBirthdayById(1, "02.02.2000");

        assertEquals("02.02.2000", result.getBirthday());
        verify(eventPublisher).publish(eq(1), eq(EventType.USER_UPDATED), any());
    }

    @Test
    void testUpdateBirthday_SameBirthday() {
        testUser.setId(1);
        testUser.setBirthday("01.01.1990");

        when(userRepository.findById(1)).thenReturn(Optional.of(testUser));

        assertThrows(NotUpdatedExpetion.class, () -> userService.updateBirthdayById(1, "01.01.1990"));
    }

    @Test
    void testUpdateBirthday_UserNotFound() {
        when(userRepository.findById(1)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> userService.updateBirthdayById(1, "02.02.2000"));
    }

    @Test
    void testUpdateNumber_Success() throws Exception {
        testUser.setId(1);
        testUser.setNumber("0123456789");

        when(userRepository.findById(1)).thenReturn(Optional.of(testUser));
        when(userRepository.save(any())).thenReturn(testUser);

        UserDTO result = userService.updateNumberById(1, "0987654321");

        assertEquals("0987654321", result.getNumber());
    }

    @Test
    void testUpdateNumber_SameNumber() {
        testUser.setId(1);
        testUser.setNumber("0123456789");

        when(userRepository.findById(1)).thenReturn(Optional.of(testUser));

        assertThrows(NotUpdatedExpetion.class, () -> userService.updateNumberById(1, "0123456789"));
    }

    @Test
    void testUpdateNumber_UserNotFound() {
        when(userRepository.findById(1)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> userService.updateNumberById(1, "0987654321"));
    }

    @Test
    void testUpdateEmail_Success() throws Exception {
        testUser.setId(1);
        testUser.setEmail("old@example.com");

        when(userRepository.findById(1)).thenReturn(Optional.of(testUser));
        when(userRepository.save(any())).thenReturn(testUser);

        UserDTO result = userService.updateEmailById(1, "new@example.com");

        assertEquals("new@example.com", result.getEmail());
    }

    @Test
    void testUpdateEmail_SameEmail() {
        testUser.setId(1);
        testUser.setEmail("old@example.com");

        when(userRepository.findById(1)).thenReturn(Optional.of(testUser));

        assertThrows(NotUpdatedExpetion.class, () -> userService.updateEmailById(1, "old@example.com"));
    }

    @Test
    void testUpdateEmail_UserNotFound() {
        when(userRepository.findById(1)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> userService.updateEmailById(1, "new@example.com"));
    }

    @Test
    void testUpdateNotes_Success() throws Exception {
        testUser.setId(1);
        testUser.setNotes("Initial notes");

        when(userRepository.findById(1)).thenReturn(Optional.of(testUser));
        when(userRepository.save(any())).thenReturn(testUser);

        UserDTO result = userService.updateNotesById(1, "Updated notes");

        assertEquals("Updated notes", result.getNotes());
    }

    @Test
    void testUpdateNotes_SameNotes() {
        testUser.setId(1);
        testUser.setNotes("Initial notes");

        when(userRepository.findById(1)).thenReturn(Optional.of(testUser));

        assertThrows(NotUpdatedExpetion.class, () -> userService.updateNotesById(1, "Initial notes"));
    }

    @Test
    void testUpdateNotes_UserNotFound() {
        when(userRepository.findById(1)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> userService.updateNotesById(1, "Updated notes"));
    }


    }
