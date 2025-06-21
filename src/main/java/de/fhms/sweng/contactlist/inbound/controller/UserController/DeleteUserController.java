package de.fhms.sweng.contactlist.inbound.controller.UserController;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.core.Authentication;

import de.fhms.sweng.contactlist.inbound.Security.CustomUserDetails;
import de.fhms.sweng.contactlist.model.Services.UserServices.UserDeleteService;

/**
 * REST controller for deleting users.
 * Provides endpoints to delete a user by ID or by email for authenticated users.
 */
@RestController
@RequestMapping("/rest/user")
public class DeleteUserController {

    //TODO ADD POSTMAN TEST FOR THIS APIs

    private static final Logger logger = LoggerFactory.getLogger(DeleteUserController.class);

    @Autowired
    private UserDeleteService userService;

    /**
     * Deletes the authenticated user by their user ID.
     *
     * @param authentication the authentication object containing user details
     */
    @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @DeleteMapping("/deleteUser")
    public void deleteUserById(Authentication authentication) {
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        int userId = userDetails.getId();
        logger.trace("Received request to delete user by ID: {}", userId);
        userService.deleteUserById(userId);
        logger.trace("User deleted by ID: {}", userId);
    }

    /**
     * Deletes the authenticated user by their email address.
     *
     * @param authentication the authentication object containing user details
     */
    @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @DeleteMapping("/deleteUser/email")
    public void deleteUseByEmail(Authentication authentication) {
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        String email = userDetails.getUsername();
        logger.trace("Received request to delete user by email: {}", email);
        userService.deleteUserByEmail(email);
        logger.trace("User deleted by email: {}", email);
    }
}
