package de.fhms.sweng.contactlist.model.Service.User;  
// src/test/java/com/example/demo/UserServiceIntegrationTest.java

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static org.mockito.ArgumentMatchers.any;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;

import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.Exception.NotFoundException;
import de.fhms.sweng.contactlist.model.Services.UserServices.UserGetService;
import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.outbound.UserRepository;


@AutoConfigureMockMvc
@ExtendWith(MockitoExtension.class)
//todo sctive profile test @ 
class UserMangerSerrivceTest2 {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserGetService userService;

    @Mock
    private PasswordEncoder passwordEncoder;


    @Test
    void getOneUserById_shouldReturnUserAndResetPremium_whenPremiumExpired() {
        // given
        User user = new User();
        user.setId(1);
        user.setEmail("alice@example.com");
        user.setPremiumUser(true);
        user.setPremiumUntil(LocalDate.now().minusDays(1)); // abgelaufen

        when(userRepository.findById(1)).thenReturn(Optional.of(user));
        when(userRepository.save(any(User.class))).thenAnswer(i -> i.getArguments()[0]); // return updated user

        // when
        UserDTO result = userService.getOneUserById(1);

        // then
        assertEquals("alice@example.com", result.getEmail());
        assertFalse(result.isPremiumUser()); // Premium muss zurückgesetzt worden sein
        verify(userRepository).save(user); // sicherstellen, dass gespeichert wurde
    }

    @Test
    void getOneUserById_shouldThrowNotFoundException_whenUserNotExists() {
        when(userRepository.findById(999)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> userService.getOneUserById(999));
    }
}

