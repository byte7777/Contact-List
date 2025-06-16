package de.fhms.sweng.contactlist.inbound.controller.UserController;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import de.fhms.sweng.contactlist.inbound.Security.CustomUserDetails;
import de.fhms.sweng.contactlist.inbound.Security.JwtProvider;
import de.fhms.sweng.contactlist.inbound.Security.JwtValidator;
import de.fhms.sweng.contactlist.inbound.dto.LoginDTO;
import de.fhms.sweng.contactlist.inbound.dto.PasswordChangeRequest;
import de.fhms.sweng.contactlist.inbound.dto.RegisterDTO;
import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.Role;
import de.fhms.sweng.contactlist.model.Services.UserServices.UserManageService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/rest/users")
class UserManagerController {

    private static final Logger LOGGER = LoggerFactory.getLogger(UserManagerController.class);

    @Autowired
    private UserManageService userService;
    @Autowired
    private JwtProvider jwtProvider;
    @Autowired
    private JwtValidator jwtValidator;

    /**
     * Registers a new user and returns a JWT token.
     *
     * @param newUser The new user to register.
     * @return JWT token for the registered user.
     */ 
    @PostMapping("/register")
    public String registerUser(@RequestBody @Valid RegisterDTO newUser) {
        LOGGER.debug("Received registerUser request for email: {}", newUser.getEmail());
        UserDTO user = this.userService.registerUser(newUser);
        LOGGER.debug("User registered successfully with id: {}", user.getId());
        return jwtProvider.createJwt(user.getId(), user.getEmail(), user.getRole());
    }

    /**
     * Authenticates a user and returns a JWT token.
     *
     * @param userEmail The user's email.
     * @param password The user's password.
     * @return JWT token for the authenticated user.
     */
    @PostMapping("/login")
    public String loginUser(@RequestBody LoginDTO userdto) {
        LOGGER.debug("Received loginUser request for email: {}", userdto.getEmail());
        UserDTO user = userService.loginUser(userdto.getEmail(), userdto.getPassword());
        LOGGER.debug("User with email {} authenticated successfully", userdto.getEmail());
        return jwtProvider.createJwt(user.getId(), userdto.getEmail(), user.getRole());
    }
        //via #id == authentication.principal.id kann ein User sich nur mit seiner eigen id die methode aufrufen und kein anderer Benutzer
    // #id ist die id von aufruf, also vom path und die auth...prin... .id ist das aus dem JWT -> damit kann man dann nur die Funktion für sich selber
    //@PreAuthorize("#id == authentication.principal.id" ) //or hasAuthority('ADMIN')")

    /**
     * Changes the password for the authenticated user.
     *
     * @param Authorization The JWT token from the request header.
     * @param pw The new password.
     * @return Success message.
     */
    @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @PutMapping("/change-pw/")
    public String changePW(Authentication authorization, @RequestBody String pw) {
       CustomUserDetails userDetails = (CustomUserDetails) authorization.getPrincipal();
        int id = userDetails.getId();
        LOGGER.debug("Received changePW request for user id: {}", id);
        userService.changePw(pw, id);
        LOGGER.debug("Password changed successfully for user id: {}", id);
        return "Passwort wurde erfolgreich geändert ";
    }

    /**
     * Adds premium status to the authenticated user.
     *
     * @param Authorization The JWT token from the request header.
     * @return Updated UserDTO with premium status.
     */
    @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @PutMapping("/premium/")
    public UserDTO addPremium(Authentication authorization) {
        CustomUserDetails userDetails = (CustomUserDetails) authorization.getPrincipal();
        int id = userDetails.getId();
        LOGGER.debug("Received addPremium request for user id: {}", id);
        UserDTO updatedUser = this.userService.addPremiumToUserById(id);
        LOGGER.debug("Premium status added for user id: {}", id);
        return updatedUser;
    }

    //TODO GROSSE SICHERHEITSLÜCKE !!!
    @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @PutMapping("/newAdmin")
    public String newAdmin(Authentication authorization) {
        CustomUserDetails userDetails = (CustomUserDetails) authorization.getPrincipal();
        int id = userDetails.getId();
       UserDTO userdto = this.userService.newAdmin(id);
        return jwtProvider.createJwt(id, userdto.getEmail(), userdto.getRole());
    }

}