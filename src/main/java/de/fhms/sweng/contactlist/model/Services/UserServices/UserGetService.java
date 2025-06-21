package de.fhms.sweng.contactlist.model.Services.UserServices;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import de.fhms.sweng.contactlist.inbound.dto.AddressDTO;
import de.fhms.sweng.contactlist.inbound.dto.SimpleUserDTO;
import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.Exception.NotFoundException;
import de.fhms.sweng.contactlist.model.Address;
import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.outbound.UserRepository;
import jakarta.annotation.Generated;
import jakarta.transaction.Transactional;
import jakarta.validation.constraints.Email;

@Service
@Transactional
public class UserGetService {

     private final Logger LOGGER = LoggerFactory.getLogger(getClass());

      @Autowired
      private UserRepository userRepository;
    
   
    /**
     * returns the User of the givin ID from DB 
     * @param id the Id of the user
     * @return the user of the User
     * @throws NotFoundException when the user is not found in the db
     * @throws Exception for unecceptet db errors, so for general errors ex. DataAccessException, ConstraintViolationException, JpaSystemException, IllegalArgumentException ...
     */
    public UserDTO getOneUserById(int id) throws NotFoundException {
        LOGGER.trace("Started getOneUserById for user ID {}", id);
        //seachers the User from the db
        LOGGER.info("Attempting to search user with ID {} inside the db", id);
        User user =  userRepository.findById(id)
        .orElseThrow(() -> new NotFoundException("User with id " + id + " was not found inside the db")); //if the user is not found in the DB
        
        //CHECK IF THE USER HAS PREMIUM 
        if (user.getPremiumUntil() != null && LocalDate.now().isAfter(user.getPremiumUntil())) {
        user.setPremiumUser(false);
        user.setPremiumUntil(null);
        userRepository.save(user);  // Status dauerhaft aktualisieren
        } //TODO dazu noch gedanken machen wie man das am besten implementiert 
        
        return createUserDTO(user);
    }

     /**
     * returns the User of the from DB 
     * @param 
     * @return the user of the User
     * @throws NotFoundException when the user is not found in the db
     * @throws Exception for unecceptet db errors, so for general errors ex. DataAccessException, ConstraintViolationException, JpaSystemException, IllegalArgumentException ...
     */
    public UserDTO getOneUserByEmail(String email) throws NotFoundException {
        LOGGER.trace("Started getOneUserByEmail for user ID {}", email);

        if (!isValidEmail(email)) {
        throw new IllegalArgumentException("Invalid email format");
        }

        //seachers the User from the db
        LOGGER.info("Attempting to search user with ID {} inside the db", email);
        User user =  userRepository.findByEmail(email);
        if (user.getEmail() == null || user.getEmail() == "" ) throw new NotFoundException("User with email " + email + " was not found inside the db"); //if the user is not found in the DB
       
        //CHECK IF THE USER HAS PREMIUM 
        if (user.getPremiumUntil() != null && LocalDate.now().isAfter(user.getPremiumUntil())) {
        user.setPremiumUser(false);
        user.setPremiumUntil(null);
        userRepository.save(user);  // Status dauerhaft aktualisieren
       } //TODO dazu noch gedanken machen wie man das am besten implementiert 
       
       return createUserDTO(user);
    }

    /**
     * Retrieves a simplified user (SimpleUserDTO) by their ID.
     *
     * @param id The ID of the user.
     * @return A SimpleUserDTO containing basic user information.
     * @throws NotFoundException If the user or their email is not found in the database.
     */
    public SimpleUserDTO getSimpleUserById(int id) {
        LOGGER.trace("Started getSimpleUserById for user ID {}", id);

        LOGGER.info("Attempting to search user with ID {} inside the db", id);        
        User user = userRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("User was not found inside the DB with Id: " + id));

        String email = user.getEmail();
        if (email == null) {
            LOGGER.warn("Email was not found for user with ID {}", id);
            throw new NotFoundException("Email was not found inside the DB");
        }
        LOGGER.info("GET-Request of email of the User successful with ID {}", id);
        return createSimpleUserDTO(user);
    }

    /**
     * Retrieves a simplified user (SimpleUserDTO) by their email.
     *
     * @param email The email of the user.
     * @return A SimpleUserDTO containing basic user information.
     * @throws NotFoundException If the user or their email is not found in the database.
     * @throws IllegalArgumentException If the email format is invalid.
     */
    public SimpleUserDTO getSimpleUserByEmail(String email) {
        LOGGER.trace("Started getSimpleUserByEmail for email {}", email);

        if (!isValidEmail(email)) {
            LOGGER.warn("Invalid email format provided: {}", email);
            throw new IllegalArgumentException("Invalid email format");
        }

        LOGGER.info("Attempting to search user with email {} inside the db", email);        
        User user = userRepository.findByEmail(email);

        if (user == null || user.getEmail() == null) {
            LOGGER.warn("User or email was not found for email {}", email);
            throw new NotFoundException("Email was not found inside the DB");
        }
        LOGGER.info("GET-Request of email of the User successful with email {}", email);
        return createSimpleUserDTO(user);
    }

    /**
     * Retrieves the Email of a user by their ID.
     *
     * @param id The ID of the user.
     * @return The updated email.
     * @throws NotFoundException If the user or their Email is not found in the database.
     * @throws Exception For unexpected database errors.
     */
    public UserDTO getEmailById(int id) throws NotFoundException {
    LOGGER.trace("Started getBrithdayById for user ID {}", id);

        LOGGER.info("Attempting to search user with ID {} inside the db", id);        
        User user = userRepository.findById(id)
        .orElseThrow(() -> new NotFoundException("User was not found inside the DB with Id: " + id));
    
        String email = user.getEmail();
        if (email == null) throw new NotFoundException("Email was not found inside the DB");
        LOGGER.info("GET-Request of email of the User successful with ID {}", id);
        return createUserDTO(user);
    }

    /* dead code ig ?? //TODO
    /**
     * Retrieves all users from the database.
     *
     * @return A list of all users.
     *//* 
    public List<UserDTO> getAllUsers() {
        LOGGER.info("Fetching all users from the database");
        List<User> userListEnlist = userRepository.findAll();
        
        //change from Entity to DTO
        List <UserDTO> userListDTO = new ArrayList<UserDTO>();
        for (User user: userListEnlist ) {
            UserDTO userDTO = createUserDTO(user);
            userListDTO.add(userDTO);
        }
        return userListDTO; 
    } */ 
    
    //many User //many User //many User //many User //many User //many User //many User //many User 
      //many User //many User //many User //many User //many User //many User //many User //many User 
        //many User //many User //many User //many User //many User //many User //many User //many User 
          //many User //many User //many User //many User //many User //many User //many User //many User 



    /**
     * Retrieves all users with the given first name from the database.
     *
     * @param firstname The first name of the users to search for.
     * @return A list of UserDTOs for users with the given first name.
     * @throws NotFoundException If no users with the given first name are found in the database.
     */
    public List<UserDTO> getAllUsersWithFirstName(String firstname) throws NotFoundException {
        LOGGER.trace("started getAllUsersWithFristName");

        LOGGER.info("Attempting to search user with firstname {} inside the db", firstname);
        //check if the User is inside the db
        List<User> userList = userRepository.findAllByFirstname(firstname);
        if (userList.isEmpty()) {
            throw new NotFoundException("No users found with firstname: " + firstname);
        }

        LOGGER.info("GET-Request was succesful for every user with the firstname {}", firstname);
        return createListUserDTO(userList); //retrun the DTO 
    }

    /**
     * Retrieves all users with the given last name from the database.
     *
     * @param lastname The last name of the users to search for.
     * @return A list of UserDTOs for users with the given last name.
     * @throws NotFoundException If no users with the given last name are found in the database.
     */
    public List<UserDTO> getAllUsersWithLastName(String lastname) throws NotFoundException {
        LOGGER.trace("started getAllUsersWithFristName");

        LOGGER.info("Attempting to search user with lastname {} inside the db", lastname);
        //check if the User is inside the db
        List<User> userList = userRepository.findAllByLastname(lastname);
        if (userList.isEmpty()) {
            throw new NotFoundException("No users found with lastname: " + lastname);
        }

        LOGGER.info("GET-Request was succesful for every user with the lastname {}", lastname);
        return createListUserDTO(userList); //retrun the DTO  
    }
    
    /**
     * Retrieves all users with the given age from the database.
     *
     * @param age The age of the users to search for.
     * @return A list of UserDTOs for users with the given age.
     * @throws NotFoundException If no users with the given age are found in the database.
     */
    public List<UserDTO> getAllUsersWithAge(int age) throws NotFoundException {
        LOGGER.trace("started getAllUsersWithAge");

        LOGGER.info("Attempting to search user with the age of {} inside the db", age);
        //check if the User is inside the db
        List<User> userList = userRepository.findAllByAge(age);
        if (userList.isEmpty()) {
           throw new NotFoundException("No users found with the age: " + age); }

        LOGGER.info("GET-Request was succesful for every user with the age {}", age);
        return createListUserDTO(userList); //retrun the DTO 
    }   

    /**
     * Retrieves all users with the given birthday from the database.
     *
     * @param birthday The birthday of the users to search for.
     * @return A list of UserDTOs for users with the given birthday.
     * @throws NotFoundException If no users with the given birthday are found in the database.
     */
    public List<UserDTO> getAllUsersWithBrithday(String birthday) throws NotFoundException {
        LOGGER.trace("started getAllUsersWithFristName");

        if (!isValidBirthday(birthday)) {
        throw new IllegalArgumentException("Invalid birthday format");
        }

        LOGGER.info("Attempting to search user with the birthday of {} inside the db", birthday);
        //check if the User is inside the db
        List<User> userList = userRepository.findAllByBirthday(birthday);
        if (userList.isEmpty()) {
            throw new NotFoundException("No users found with the age: " + birthday);
        }

        LOGGER.info("GET-Request was succesful for every user with the birthday {}", birthday);
        return createListUserDTO(userList); //retrun the DTO 
    }

    /**
     * Retrieves all users with the given phone number from the database.
     *
     * @param number The phone number of the users to search for.
     * @return A list of UserDTOs for users with the given phone number.
     * @throws NotFoundException If no users with the given phone number are found in the database.
     */
    public List<UserDTO> getAllUsersWithNumber(String number) throws NotFoundException {
        LOGGER.trace("started getAllUsersWithNumber");

        if (!isValidNumber(number)) {
        throw new IllegalArgumentException("Invalid phone number format");
        }

        LOGGER.info("Attempting to search user with the number of {} inside the db", number);
        //check if the User is inside the db
        List<User> userList = userRepository.findAllByNumber(number);
        if (userList.isEmpty()) {
            throw new NotFoundException("No users found with the number: " + number);
        }

        LOGGER.info("GET-Request was succesful for every user with the number {}", number);
        return createListUserDTO(userList); //retrun the DTO 
    }

    /**
     * 
     *Retrieves the Email of a user by their ID.
     *
     * @param id The ID of the user.
     * @return The updated Notes
     * @throws NotFoundException If the user is not found in the database.
     * @throws Exception For unexpected database errors.
     */
    public UserDTO getNotesById(Integer id) throws NotFoundException {
    LOGGER.trace("Started getBrithdayById for user ID {}", id);

        LOGGER.info("Attempting to search user with ID {} inside the db", id);   
        User user = userRepository.findById(id)
        .orElseThrow(() -> new NotFoundException("Users Notes was not found inside the DB with Id: " + id));

        LOGGER.info("GET-Request of Birthd of the User successful with ID {}", id);
        //notes are allowed to be null or empty
        return createUserDTO(user);
    }

     @Generated("jacoco-exclude")
public UserDTO createUserDTO(User userEnitiy) {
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
        .setAddressDTO(userEnitiy.getAddress() != null
            ? createAddressDTO(userEnitiy.getAddress())
            : null
        );
}

        /**
         * Maps an Address entity to an AddressDTO.
         *
         * @param address The Address entity to be mapped.
         * @return The mapped AddressDTO object.
         */
        @Generated("jacoco-exclude")
        public AddressDTO createAddressDTO(Address address) {
            LOGGER.debug("Mapping Address entity to AddressDTO");
            return new AddressDTO()
                .setId(address.getId())
                .setStreet(address.getStreet())
                .setCity(address.getCity())
                .setState(address.getState())
                .setZipCode(address.getZipCode())
                .setCountry(address.getCountry());
        }

    private SimpleUserDTO createSimpleUserDTO(User user) {
        SimpleUserDTO dto = new SimpleUserDTO();
        dto.setId(user.getId());
        dto.setFirstname(user.getFirstname());
        dto.setLastname(user.getLastname());
        dto.setAge(user.getAge());
        dto.setBirthday(user.getBirthday());
        dto.setNumber(user.getNumber());
        dto.setEmail(user.getEmail());
        dto.setNotes(user.getNotes());
        dto.setRole(user.getRole());
        dto.setAddressDTO(user.getAddress() != null ? createAddressDTO(user.getAddress()) : null);
        return dto;
    }


     private List<UserDTO> createListUserDTO(List<User> userListEntity) {
        List<UserDTO> usersFriendListDtos = userListEntity.stream()
            .map(user -> this.createUserDTO(user))
            .collect(Collectors.toList());
        return usersFriendListDtos; 
    }

     private boolean isValidEmail(String email) {
        // Regex erlaubt Umlaute im lokalen Teil
        String emailRegex = "^[\\wäöüÄÖÜß.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$";
        return email != null && email.matches(emailRegex);
    }

    private boolean isValidNumber(String number) {
        String phoneRegex = "^(\\+)?[0-9]{8,15}$";
        return number != null && number.matches(phoneRegex);
    }
    
    private boolean isValidBirthday(String birthday) {
        String birthdayRegex = "^([0-2][0-9]|3[0-1])\\.(0[1-9]|1[0-2])\\.\\d{4}$";
        return birthday != null && birthday.matches(birthdayRegex);
    }

}
