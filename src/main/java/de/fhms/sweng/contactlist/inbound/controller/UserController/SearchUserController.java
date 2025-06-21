package de.fhms.sweng.contactlist.inbound.controller.UserController;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import de.fhms.sweng.contactlist.inbound.Security.CustomUserDetails;
import de.fhms.sweng.contactlist.inbound.Security.JwtValidator;
import de.fhms.sweng.contactlist.inbound.dto.AddressDTO;
import de.fhms.sweng.contactlist.inbound.dto.SimpleUserDTO;
import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.Services.AddressService.ManageAddressService;
import de.fhms.sweng.contactlist.model.Services.UserServices.UserGetService;

/**
 * REST controller for searching and retrieving user information.
 * Provides endpoints for users and admins to search for users by various criteria.
 */
@RestController
@RequestMapping("/rest/user/search")
public class SearchUserController {

    private static final Logger logger = LoggerFactory.getLogger(SearchUserController.class);

    @Autowired
    private UserGetService userGetService;
    @Autowired
    private ManageAddressService addressService;
    @Autowired
    private JwtValidator jwtValidator;

    /**
     * Retrieves the authenticated user by their ID.
     *
     * @param authorization the authentication object containing user details
     * @return the UserDTO of the authenticated user
     */
    @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @GetMapping("/getOne/")
    public UserDTO findUserById(Authentication authorization) {
        CustomUserDetails userDetails = (CustomUserDetails) authorization.getPrincipal();
        int id = userDetails.getId();
        logger.trace("Request to get user by ID: {}", id);
        return userGetService.getOneUserById(id);
    }

    /**
     * Retrieves the authenticated user by their email.
     *
     * @param authorization the authentication object containing user details
     * @return the UserDTO of the authenticated user
     */
    @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @GetMapping("/get/")
    public UserDTO findUsersByEmail(Authentication authorization) {
        CustomUserDetails userDetails = (CustomUserDetails) authorization.getPrincipal();
        String email = userDetails.getEmail();
        logger.trace("Request to get user by email: {}", email);
        return userGetService.getOneUserByEmail(email);
    }

    /**
     * Retrieves the address of the authenticated user.
     *
     * @param authorization the authentication object containing user details
     * @return the AddressDTO of the authenticated user
     */
    @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @GetMapping("/adress")
    public AddressDTO getUserAdressById(Authentication authorization) {
        CustomUserDetails userDetails = (CustomUserDetails) authorization.getPrincipal();
        int id = userDetails.getId();
        logger.trace("Request to get address for user ID: {}", id);
        return addressService.getAddressById(id);
    }

    /**
     * Retrieves a simple user DTO by user ID.
     *
     * @param id the user's ID
     * @return the SimpleUserDTO of the user
     */
    @GetMapping("/getSimpleUser/id/{id}")
    public SimpleUserDTO findSimpleUserById(@PathVariable int id) {
        logger.trace("Request to get simple user by ID: {}", id);
        return userGetService.getSimpleUserById(id);
    }

    /**
     * Retrieves a simple user DTO by email.
     *
     * @param email the user's email
     * @return the SimpleUserDTO of the user
     */
    @GetMapping("/getSimpleUser/email/{email}")
    public SimpleUserDTO findSimpleUserById(@PathVariable String email) {
        logger.trace("Request to get simple user by email: {}", email);
        return userGetService.getSimpleUserByEmail(email);
    }

    // Admin endpoints

    /**
     * Retrieves a user by ID (admin only).
     *
     * @param id the user's ID
     * @return the UserDTO of the user
     */
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @GetMapping("/admin/getOne/{id}")
    public UserDTO findUserByIdAdmin(@PathVariable int id) {
        logger.trace("Admin request to get user by ID: {}", id);
        return userGetService.getOneUserById(id);
    }

    /**
     * Retrieves the address of a user by ID (admin only).
     *
     * @param id the user's ID
     * @return the AddressDTO of the user
     */
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @GetMapping("/admin/address/get/{id}")
    public AddressDTO getUserAdressByIdAdmin(@PathVariable int id) {
        logger.trace("Admin request to get address for user ID: {}", id);
        return addressService.getAddressById(id);
    }

    /**
     * Retrieves all users with the given first name (admin only).
     *
     * @param firstname the first name to search for
     * @return a list of UserDTOs
     */
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @GetMapping("/admin/all/firstname/{firstname}")
    public List<UserDTO> getAllUsersWithFirstName(@PathVariable String firstname) {
        logger.trace("Admin request to get all users with first name: {}", firstname);
        return this.userGetService.getAllUsersWithFirstName(firstname);
    }

    /**
     * Retrieves all users with the given last name (admin only).
     *
     * @param lastname the last name to search for
     * @return a list of UserDTOs
     */
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @GetMapping("/admin/all/lastname/{lastname}")
    public List<UserDTO> getAllUsersWithLastName(@PathVariable String lastname) {
        logger.trace("Admin request to get all users with last name: {}", lastname);
        return this.userGetService.getAllUsersWithLastName(lastname);
    }

    /**
     * Retrieves all users with the given age (admin only).
     *
     * @param age the age to search for
     * @return a list of UserDTOs
     */
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @GetMapping("/admin/all/age/{age}")
    public List<UserDTO> getAllUsersWithAge(@PathVariable int age) {
        logger.trace("Admin request to get all users with age: {}", age);
        return this.userGetService.getAllUsersWithAge(age);
    }

    /**
     * Retrieves all users with the given birthday (admin only).
     *
     * @param birthday the birthday to search for
     * @return a list of UserDTOs
     */
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @GetMapping("/admin/all/birthday/{birthday}")
    public List<UserDTO> getAllUsersWithBirthday(@PathVariable String birthday) {
        logger.trace("Admin request to get all users with birthday: {}", birthday);
        return this.userGetService.getAllUsersWithBrithday(birthday);
    }

    /**
     * Retrieves all users with the given number (admin only).
     *
     * @param number the number to search for
     * @return a list of UserDTOs
     */
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @GetMapping("/admin/all/number/{number}")
    public List<UserDTO> getAllUsersWithNumber(@PathVariable String number) {
        logger.trace("Admin request to get all users with number: {}", number);
        return this.userGetService.getAllUsersWithNumber(number);
    }

    /**
     * Retrieves the notes for the authenticated user.
     * Only returns notes the user is allowed to see.
     *
     * @param Authorization the JWT authorization header
     * @return the UserDTO containing the user's notes
     */
    @PreAuthorize("isAuthenticated() or hasAuthority('ROLE_ADMIN')")
    @GetMapping("/getUserNotes/{id}")
    public UserDTO getUsersNotes(@RequestHeader String Authorization) {
        int id = jwtValidator.getUserId(Authorization.substring(7));
        logger.trace("Request to get notes for user ID: {}", id);
        return this.userGetService.getNotesById(id);
    }
}