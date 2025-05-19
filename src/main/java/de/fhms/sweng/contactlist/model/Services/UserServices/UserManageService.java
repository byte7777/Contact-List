package de.fhms.sweng.contactlist.model.Services.UserServices;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;

import de.fhms.sweng.contactlist.inbound.Security.JwtProvider;
import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.Address;
import de.fhms.sweng.contactlist.model.Role;
import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.model.EventPublisher.EventPublisher;
import de.fhms.sweng.contactlist.model.EventPublisher.EventType;
import de.fhms.sweng.contactlist.model.EventPublisher.PayloadInformationEvent;
import de.fhms.sweng.contactlist.model.EventPublisher.Outbox.OutboxEvent;
import de.fhms.sweng.contactlist.model.EventPublisher.Outbox.OutboxEventService;
import de.fhms.sweng.contactlist.model.Exception.NotFoundException;
import de.fhms.sweng.contactlist.model.Exception.OutboxDeliveryException;
import de.fhms.sweng.contactlist.model.Exception.AlreadyExisits;
import de.fhms.sweng.contactlist.outbound.UserRepository;
import de.fhms.sweng.contactlist.outbound.Event.Outbox.OutboxRepository;

@Service
public class UserManageService {
    
    private final Logger LOGGER = LoggerFactory.getLogger(getClass());

    @Autowired
    private UserRepository userRepository;

    // Security components
    private JwtProvider jwtProvider;
    private AuthenticationManager authenticationManager; 
    private PasswordEncoder passwordEncoder;

    //Event Stuff ?
    private OutboxRepository outboxRepository;
    private ObjectMapper objectMapper;

    private OutboxEventService eventPublisher;
    

    /**
     * Registers a new user in the system.
     * If the user already exists in the database, an exception is thrown.
     * For updating an existing user, use the specific update method.
     *
     * @param userDTO The UserDTO object containing the user's details.
     * @return A JWT token for the newly registered user.
     * @throws NotFoundException If the user cannot be found after registration.
     * @throws AlreadyExisits If a user with the same email already exists.
     * @throws JsonProcessingException 
     */
    public String registerUser(UserDTO userDTO) throws NotFoundException, AlreadyExisits {
        LOGGER.trace("Started registerUser method");
        if (userDTO == null) {
            LOGGER.error("The given UserDTO is null");
            throw new IllegalArgumentException("User was null");
        }

        if (isEmailExisting(userDTO.getEmail())) {
            LOGGER.warn("User with email {} already exists", userDTO.getEmail());
            throw new AlreadyExisits("User already exists");
        }

        User userEntity = createNewUser(userDTO);
        LOGGER.debug("Mapped UserDTO to User entity: {}", userEntity);

        userRepository.save(userEntity);
        LOGGER.info("User with ID {} has been saved successfully", userEntity.getId());

        User user = userRepository.findByEmail(userDTO.getEmail());
        if (user == null) {
            LOGGER.error("User with email {} was not found in the database after registration", userDTO.getEmail());
            throw new NotFoundException("User was not found inside the DB after creating");
        }

        //event-update new User !
    
        PayloadInformationEvent payload = new PayloadInformationEvent(user.getId(), Map.of("firstname", "Max"));
        payload.setId(user.getId());
        payload.setNewFields(Map.of("firstname", user.getFirstname()));
        payload.setNewFields(Map.of("lastname", user.getLastname()));
        payload.setNewFields(Map.of("email", user.getEmail()));
        payload.setNewFields(Map.of("password", user.getPassword()));
        payload.setNewFields(Map.of("role", user.getRole()));
        
        eventPublisher.publish("User", user.getId(), EventType.USER_CREATED, payload);


        LOGGER.info("JWT token created for user with ID {}", user.getId());
        return jwtProvider.createJwt(user.getEmail(), Role.USER);

    }

    /**
     * Authenticates a user and generates a JWT token.
     *
     * @param email The email of the user.
     * @param password The password of the user.
     * @return A JWT token for the authenticated user.
     * @throws NotFoundException If the user is not found.
     * @throws AlreadyExisits If the user is already logged in (optional logic).
     */
    public Role loginUser(String email, String password) throws NotFoundException, AlreadyExisits {
        LOGGER.trace("Started loginUser method for email {}", email);
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(email, password));

        LOGGER.info("User with email {} authenticated successfully", email);
        return userRepository.findByEmail(email).getRole();
    }

    /**
     * Changes the password of a user.
     *
     * @param user The User object containing the updated password.
     * @return The updated User object.
     */
    public User changePw(User user) {
        LOGGER.trace("Started changePw method for user ID {}", user.getId());
        // TODO: Implement password change logic
        LOGGER.warn("Password change logic is not yet implemented");
        return null;
    }

    /**
     * Checks if an email already exists in the database.
     *
     * @param email The email to check.
     * @return True if the email exists, false otherwise.
     */
    private boolean isEmailExisting(String email) {
        LOGGER.debug("Checking if email {} exists in the database", email);
        return userRepository.findByEmail(email) != null;
    }

    /**
     * Maps a UserDTO to a new User entity.
     * If the UserDTO contains an address, it is also mapped; otherwise, an empty address is created.
     *
     * @param userDTO The UserDTO to map.
     * @return The mapped User entity.
     */
    private User createNewUser(UserDTO userDTO) {
        LOGGER.debug("Mapping UserDTO to User entity");
        Address address;
        if (userDTO.getAddressDTO() != null) {
            LOGGER.debug("Mapping AddressDTO to Address entity");
            address = new Address()
                .setStreet(userDTO.getAddressDTO().getStreet())
                .setCity(userDTO.getAddressDTO().getCity())
                .setZipCode(userDTO.getAddressDTO().getZipCode())
                .setState(userDTO.getAddressDTO().getState())
                .setCountry(userDTO.getAddressDTO().getCountry());
        } 
        else {
            LOGGER.debug("No AddressDTO provided, creating an empty Address entity");
            address = new Address();
        }

        User user = new User()
            .setFirstname(userDTO.getFirstname())
            .setLastname(userDTO.getLastname())
            .setEmail(userDTO.getEmail())
            .setAddress(address)
            .setPassword(passwordEncoder.encode(userDTO.getPassword()))
            .setRole(Role.USER);

        LOGGER.debug("Created new User entity: {}", user);
        return user;
    }
}
