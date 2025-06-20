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
import de.fhms.sweng.contactlist.inbound.dto.AddressDTO;
import de.fhms.sweng.contactlist.inbound.dto.RegisterDTO;
import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.Address;
import de.fhms.sweng.contactlist.model.EventPublisher.EventType;
import de.fhms.sweng.contactlist.model.EventPublisher.Outbox.OutboxEventService;
import de.fhms.sweng.contactlist.model.EventPublisher.PayloadInformationEvent;
import de.fhms.sweng.contactlist.model.Exception.AlreadyExisitsException;
import de.fhms.sweng.contactlist.model.Exception.NotFoundException;
import de.fhms.sweng.contactlist.model.externalApiClients.FeignClients.address.AddressValidationService;
import de.fhms.sweng.contactlist.model.FriendList;
import de.fhms.sweng.contactlist.model.Role;
import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.outbound.Event.Outbox.OutboxRepository;
import de.fhms.sweng.contactlist.outbound.UserRepository;
import jakarta.annotation.Generated;
import jakarta.transaction.Transactional;

@Service
@Transactional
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

    @Autowired
    private AddressValidationService addressValidationService;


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
    public UserDTO registerUser(RegisterDTO registerDTO) throws NotFoundException, AlreadyExisitsException {
        LOGGER.trace("Started registerUser method");
        if (registerDTO == null) {
            LOGGER.error("The given UserDTO is null");
            throw new IllegalArgumentException("User was null");
        }


        if (isEmailExisting(registerDTO.getEmail())) {
            LOGGER.warn("User with email {} already exists", registerDTO.getEmail());
            throw new AlreadyExisitsException("User already exists");
        }

        User userEntity = createNewUser(registerDTO);
        LOGGER.debug("Mapped UserDTO to User entity: {}", userEntity);

        userRepository.save(userEntity);
        LOGGER.info("User with ID {} has been saved successfully", userEntity.getId());

        userEntity = userRepository.findByEmail(registerDTO.getEmail());
        if (userEntity == null) {
            LOGGER.error("User with email {} was not found in the database after registration", registerDTO.getEmail());
            throw new NotFoundException("User was not found inside the DB after creating");
        } 

        //message 4 asy kommunciation
        PayloadInformationEvent payload = new PayloadInformationEvent();
        payload.setId(userEntity.getId());
        payload.setNewFields(Map.of("firstname", userEntity.getFirstname()));
        payload.setNewFields(Map.of("lastname", userEntity.getLastname()));
        payload.setNewFields(Map.of("email", userEntity.getEmail()));
       // payload.setNewFields(Map.of("password", user.getPassword())); //TODO anpassen
        payload.setNewFields(Map.of("role", userEntity.getRole()));
        
        eventPublisher.publish(userEntity.getId(), EventType.USER_CREATED, payload);

        LOGGER.info("JWT token created for user with ID {}", userEntity.getId());
        return createUserDTO(userEntity);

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
    public UserDTO loginUser(String email, String password) throws NotFoundException, AlreadyExisitsException {
        LOGGER.trace("Started loginUser method for email {}", email);
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(email, password));

        LOGGER.info("User with email {} authenticated successfully", email);
        User user = userRepository.findByEmail(email);

        if (user == null) {
            throw new NotFoundException("User was not found");
        }

        return createUserDTO(user);
    }

    /**
     * Changes the password of a user.
     *
     * @param pw The User object containing the updated password.
     * @param id the id of the user
     */
    public void changePw(String pw, int id) { 
        LOGGER.trace("Started changePw method for user ID {}", id);
        LOGGER.debug("Encoding new password for user ID {}", id);
        String newPw = passwordEncoder.encode(pw);

        LOGGER.debug("Fetching user with ID {} from repository", id);
        User user = userRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("User was not found"));

        String oldpw = user.getPassword();

        LOGGER.debug("Comparing new password with the old password for user ID {}", id);
        if(newPw.equals(oldpw)) {
            LOGGER.error("Password change fail because user tried to use the same password again for user ID {}", id);
            throw new AlreadyExisitsException("New password is not allowed to be the same as the old one");
        }
        LOGGER.debug("Setting new password for user ID {}", id);
        user.setPassword(newPw);
        userRepository.save(user);
        LOGGER.info("User with ID {} has changed password successfully", id);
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
     * Promotes a user to admin by setting their role to ADMIN.
     *
     * @param id The ID of the user to promote.
     * @return The updated UserDTO with admin role.
     * @throws NotFoundException If the user with the given ID is not found.
     */
    public UserDTO newAdmin(int id) {
        LOGGER.trace("Started newAdmin method for user ID {}", id);
        User user = userRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("User with id " + id + " was not found inside the db"));

        LOGGER.info("Promoting user with ID {} to ADMIN", id);
        user.setRole(Role.ADMIN);
        userRepository.save(user);

        LOGGER.info("User with ID {} has been promoted to ADMIN successfully", id);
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
    private User createNewUser(RegisterDTO registerDTO) {
        LOGGER.debug("Mapping UserDTO to User entity");
        Address address;
        if (registerDTO.getAddressDTO() != null) {
            LOGGER.debug("Mapping AddressDTO to Address entity");
            AddressDTO dto = registerDTO.getAddressDTO();

            boolean isValid = addressValidationService.isValid(dto);
        if (!isValid) {
            throw new IllegalArgumentException("Adresse ist ungültig – Kombination aus PLZ, Ort, Bundesland und Land stimmt nicht.");
        }

            address = new Address();
            address.setStreet(dto.getStreet());
            address.setCity(dto.getCity());
            address.setZipCode(dto.getZipCode());
            address.setState(dto.getState());
            address.setCountry(dto.getCountry());
        } 
        else {
            LOGGER.debug("No AddressDTO provided, creating an empty Address entity");
            address = new Address();
        }

        User user = new User()
            .setFirstname(registerDTO.getFirstname())
            .setLastname(registerDTO.getLastname())
            .setEmail(registerDTO.getEmail())
            .setAddress(address)
            .setAge(registerDTO.getAge())
            .setBirthday(registerDTO.getBirthday())
            .setNumber(registerDTO.getNumber())
            .setNotes(registerDTO.getNotes())
            .setFriendList(new FriendList())
           .setPassword(passwordEncoder.encode(registerDTO.getPassword()))
           .setRole(Role.USER); //standard is user 

        LOGGER.debug("Created new User entity: {}", user);
        return user;
    }

    @Generated("jacoco-exclude")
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
    .setRole(userEnitiy.getRole())
    .setNotes(userEnitiy.getNotes())
    .setRole(userEnitiy.getRole())                  
    .setPremiumUser(userEnitiy.isPremiumUser())  
    .setPremiumUntil(userEnitiy.getPremiumUntil()); 
}

}
