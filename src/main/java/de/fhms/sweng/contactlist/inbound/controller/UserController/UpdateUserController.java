package de.fhms.sweng.contactlist.inbound.controller.UserController;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import de.fhms.sweng.contactlist.inbound.Security.CustomUserDetails;
import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.Services.UserServices.UserUpdateService;

/**
 * REST controller for updating user information.
 * Provides endpoints to update user details such as first name, last name, age, birthday, number, email, and notes.
 */
@RestController
@RequestMapping("/rest/users")
public class UpdateUserController {

    private static final Logger logger = LoggerFactory.getLogger(UpdateUserController.class);

    @Autowired
    private UserUpdateService userService;

    /**
     * Updates the first name of the authenticated user.
     *
     * @param authorization the authentication object containing user details
     * @param newFirstName  the new first name
     * @return the updated UserDTO
     */
    @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @PutMapping("update/firstname/{newFirstName}")
    public UserDTO updateUserFirstName(Authentication authorization, @PathVariable String newFirstName) {
        CustomUserDetails userDetails = (CustomUserDetails) authorization.getPrincipal();
        int id = userDetails.getId();
        logger.trace("Updating first name for user ID {}: {}", id, newFirstName);
        UserDTO user = this.userService.updateFirstNameById(id, newFirstName);
        logger.trace("First name updated for user ID {}: {}", id, user);
        return user;
    }

    /**
     * Updates the last name of the authenticated user.
     *
     * @param authentication the authentication object containing user details
     * @param newLastName    the new last name
     * @return the updated UserDTO
     */
    @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @PutMapping("update/lastname/{newLastName}")
    public UserDTO updateUserLastName(Authentication authentication, @PathVariable String newLastName) {
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        int id = userDetails.getId();
        logger.trace("Updating last name for user ID {}: {}", id, newLastName);
        UserDTO user = this.userService.updateLastNameById(id, newLastName);
        logger.trace("Last name updated for user ID {}: {}", id, user);
        return user;
    }

    /**
     * Updates the age of the authenticated user.
     *
     * @param authentication the authentication object containing user details
     * @param newAge         the new age
     * @return the updated UserDTO
     */
    @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @PutMapping("update/age/{newAge}")
    public UserDTO updateUserAge(Authentication authentication, @PathVariable Integer newAge) {
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        int id = userDetails.getId();
        logger.trace("Updating age for user ID {}: {}", id, newAge);
        UserDTO user = this.userService.updateAgeById(id, newAge);
        logger.trace("Age updated for user ID {}: {}", id, user);
        return user;
    }

    /**
     * Updates the birthday of the authenticated user.
     *
     * @param authentication the authentication object containing user details
     * @param birthday       the new birthday
     * @return the updated UserDTO
     */
    @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @PutMapping("update/birthday/{birthday}")
    public UserDTO updateUserBirthday(Authentication authentication, @PathVariable String birthday) {
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        int id = userDetails.getId();
        logger.trace("Updating birthday for user ID {}: {}", id, birthday);
        UserDTO user = this.userService.updateBirthdayById(id, birthday);
        logger.trace("Birthday updated for user ID {}: {}", id, user);
        return user;
    }

    /**
     * Updates the phone number of the authenticated user.
     *
     * @param authentication the authentication object containing user details
     * @param newNumber      the new phone number
     * @return the updated UserDTO
     */
    @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @PutMapping("update/number/{newNumber}")
    public UserDTO updateUserNumber(Authentication authentication, @PathVariable String newNumber) {
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        int id = userDetails.getId();
        logger.trace("Updating number for user ID {}: {}", id, newNumber);
        UserDTO user = this.userService.updateNumberById(id, newNumber);
        logger.trace("Number updated for user ID {}: {}", id, user);
        return user;
    }

    /**
     * Updates the email of the authenticated user.
     *
     * @param authentication the authentication object containing user details
     * @param newEmail       the new email address
     * @return the updated UserDTO
     */
    @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @PutMapping("update/email/{newEmail}")
    public UserDTO updateUserEmail(Authentication authentication, @PathVariable String newEmail) {
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        int id = userDetails.getId();
        logger.trace("Updating email for user ID {}: {}", id, newEmail);
        UserDTO user = this.userService.updateEmailById(id, newEmail);
        logger.trace("Email updated for user ID {}: {}", id, user);
        return user;
    }

    /**
     * Updates the notes of the authenticated user.
     *
     * @param authentication the authentication object containing user details
     * @param newNotes       the new notes
     * @return the updated UserDTO
     */
    @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @PutMapping("update/notes/{newNotes}")
    public UserDTO updateUserNotes(Authentication authentication, @PathVariable String newNotes) {
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        int id = userDetails.getId();
        logger.trace("Updating notes for user ID {}: {}", id, newNotes);
        UserDTO user = this.userService.updateNotesById(id, newNotes);
        logger.trace("Notes updated for user ID {}: {}", id, user);
        return user;
    }
}