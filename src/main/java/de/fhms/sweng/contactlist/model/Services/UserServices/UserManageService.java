package de.fhms.sweng.contactlist.model.Services.UserServices;

import java.time.LocalDate;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import de.fhms.sweng.contactlist.inbound.Security.JwtProvider;
import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.Address;
import de.fhms.sweng.contactlist.model.EventPublisher.EventType;
import de.fhms.sweng.contactlist.model.EventPublisher.Outbox.OutboxEventService;
import de.fhms.sweng.contactlist.model.EventPublisher.PayloadInformationEvent;
import de.fhms.sweng.contactlist.model.Exception.AlreadyExisitsException;
import de.fhms.sweng.contactlist.model.Exception.NotFoundException;
import de.fhms.sweng.contactlist.model.Role;
import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.outbound.Event.Outbox.OutboxRepository;
import de.fhms.sweng.contactlist.outbound.UserRepository;

@Service
public class UserManageService {
    
    private final Logger LOGGER = LoggerFactory.getLogger(getClass());

    @Autowired
    private UserRepository userRepository;

    // Security components
    @Autowired
    private JwtProvider jwtProvider;
    @Autowired
    private AuthenticationManager authenticationManager; 
    @Autowired
    private PasswordEncoder passwordEncoder;

    //Event Stuff ?
    private OutboxRepository outboxRepository;
    private ObjectMapper objectMapper;

    @Autowired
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
<<<<<<< HEAD
    public String registerUser(UserDTO userDTO) throws NotFoundException, AlreadyExisits {
=======
    public String registerUser(UserDTO userDTO) throws NotFoundException, AlreadyExisitsException {
>>>>>>> c7b70fc856214e4b2440a7145a88acc4c3871a13
        LOGGER.trace("Started registerUser method");
        if (userDTO == null) {
            LOGGER.error("The given UserDTO is null");
            throw new IllegalArgumentException("User was null");
        }

        if (isEmailExisting(userDTO.getEmail())) {
            LOGGER.warn("User with email {} already exists", userDTO.getEmail());
            throw new AlreadyExisitsException("User already exists");
        }

        User userEntity = createNewUser(userDTO);
        LOGGER.debug("Mapped UserDTO to User entity: {}", userEntity);

        userRepository.save(userEntity);
        LOGGER.info("User with ID {} has been saved successfully", userEntity.getId());

        User user = userRepository.findByEmail(userDTO.getEmail());
        if (user == null) {
            LOGGER.error("User with email {} was not found in the database after registration", userDTO.getEmail());
            throw new NotFoundException("User was not found inside the DB after creating");
        } //TODO: Muss sowas angepasst werden 

<<<<<<< HEAD
        //event-update new User !
        //TODO DAS AUSLAGERN AUF EINEN EIGENEN SERVICE DAMIT MAN NUR EINEN AUFRUF MACHEN MUSS
        String payload;
        try {
            payload = objectMapper.writeValueAsString(user);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to serialize user object", e);
        } //TODO DAS SCHEISSE SO 
        var event = new OutboxEvent(
            UUID.randomUUID(),
            "User",
            String.valueOf(user.getId()),
            "UserCreated",
            payload,
            Instant.now()
        );
=======
        //message 4 asy kommunciation
        PayloadInformationEvent payload = new PayloadInformationEvent();
        payload.setId(user.getId());
        payload.setNewFields(Map.of("firstname", user.getFirstname()));
        payload.setNewFields(Map.of("lastname", user.getLastname()));
        payload.setNewFields(Map.of("email", user.getEmail()));
        payload.setNewFields(Map.of("password", user.getPassword()));
        payload.setNewFields(Map.of("role", user.getRole()));
        
        eventPublisher.publish("User", user.getId(), EventType.USER_CREATED, payload);
>>>>>>> c7b70fc856214e4b2440a7145a88acc4c3871a13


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
    public Role loginUser(String email, String password) throws NotFoundException, AlreadyExisitsException {
        LOGGER.trace("Started loginUser method for email {}", email);
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(email, password));

        LOGGER.info("User with email {} authenticated successfully", email);
        return userRepository.findByEmail(email).getRole();
    }

    /**
     * Changes the password of a user.
     *
     * @param pw The User object containing the updated password.
     * @param id the id of the user
     */
    public void changePw(String pw, int id) {
        LOGGER.trace("Started changePw method for user ID {}", id);
        String newPw = passwordEncoder.encode(pw);

        User user = userRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("User was not found"));

        String oldpw = user.getPassword();

        if(newPw.equals(oldpw)) {
            LOGGER.error("Password change fail because user tryed to use the same password again ");
            throw new AlreadyExisitsException("New password is not alwoed to be the same as the old one");
        }
        user.setPassword(newPw);
        userRepository.save(user);
        LOGGER.info("User has changed new Password successfully");
    }

    /**
     * adds Premium to a certin User. If the user already has premium, it will be added on top of the premium status. 
     * But if the user does not have premium, it will be added first. The status isPremium will be than set on true
     * Premium will be added for 1 month 
     *
     * @param user The User object containing the updated password.
     * @return The updated User object.
     */
    public UserDTO addPremiumToUserById(int id) {
        LOGGER.trace("Started addPremiumToUserById method for user ID {}", id);
        User user =  userRepository.findById(id)
        .orElseThrow(() -> new NotFoundException("User with id " + id + " was not found inside the db")); //if the user is not found in the DB

        LocalDate premiumUntil = user.getPremiumUntil();

        if (!user.isPremiumUser()) {
            //User has non premium
            user.setPremiumUntil(LocalDate.now().plusMonths(1));
            user.setPremiumUser(true);
        } else {
            //user already has premium
            user.setPremiumUntil(premiumUntil.plusMonths(1));
        }
        LOGGER.info("User with id {} was getting added premium successfully ", id);
        userRepository.save(user);
        return createUserDTO(user);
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

       private UserDTO createUserDTO(User userEnitiy) {
    return new UserDTO()
    .setId(userEnitiy.getId())
    .setFirstname(userEnitiy.getFirstname())
    .setLastname(userEnitiy.getLastname())
    .setAge(userEnitiy.getAge())
    .setBirthday(userEnitiy.getBirthday())
    .setNumber(userEnitiy.getNumber())
    .setPassword(userEnitiy.getPassword()) 
    .setEmail(userEnitiy.getEmail())
    .setNotes(userEnitiy.getNotes())
    .setRole(userEnitiy.getRole())                  
    .setPremiumUser(userEnitiy.isPremiumUser())  
    .setPremiumUntil(userEnitiy.getPremiumUntil()); 
}
}
