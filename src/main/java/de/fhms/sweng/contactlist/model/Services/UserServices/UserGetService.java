package de.fhms.sweng.contactlist.model.Services.UserServices;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import de.fhms.sweng.contactlist.inbound.dto.FriendListDTO;
import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.FriendList;
import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.model.Exception.NotFoundException;
import de.fhms.sweng.contactlist.outbound.UserRepository;

public class UserGetService {

     private final Logger LOGGER = LoggerFactory.getLogger(getClass());

      @Autowired
      private UserRepository userRepository;

      @Autowired
      private UserGetService userService;
    
     //GET METHODS !!  GET METHODS !!  GET METHODS !!  GET METHODS !!  GET METHODS !!  GET METHODS !!  GET METHODS !! GET METHODS !! 
     //GET METHODS !!  GET METHODS !!  GET METHODS !!  GET METHODS !!  GET METHODS !!  GET METHODS !!  GET METHODS !! GET METHODS !! 
      //GET METHODS !!  GET METHODS !!  GET METHODS !!  GET METHODS !!  GET METHODS !!  GET METHODS !!  GET METHODS !! GET METHODS !! 
       //GET METHODS !!  GET METHODS !!  GET METHODS !!  GET METHODS !!  GET METHODS !!  GET METHODS !!  GET METHODS !! GET METHODS !! 
        //GET METHODS !!  GET METHODS !!  GET METHODS !!  GET METHODS !!  GET METHODS !!  GET METHODS !!  GET METHODS !! GET METHODS !! 
         //GET METHODS !!  GET METHODS !!  GET METHODS !!  GET METHODS !!  GET METHODS !!  GET METHODS !!  GET METHODS !! GET METHODS !! 
          //GET METHODS !!  GET METHODS !!  GET METHODS !!  GET METHODS !!  GET METHODS !!  GET METHODS !!  GET METHODS !! GET METHODS !! 

    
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
        //seachers the User from the db
        LOGGER.info("Attempting to search user with ID {} inside the db", email);
        User user =  userRepository.findByEmail(email);
        if (user.getEmail() == null || user.getEmail() == "" ) throw new NotFoundException("User with email " + email + " was not found inside the db"); //if the user is not found in the DB
        return createUserDTO(user);
    }
    
    /**
     * Retrieves all users from the database.
     *
     * @return A list of all users.
     */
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
    } 
    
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
        List<User> userList = userRepository.findAllByFirstName(firstname);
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
        List<User> userList = userRepository.findAllByLastName(lastname);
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
            throw new NotFoundException("No users found with the age: " + age);
        }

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

        LOGGER.info("Attempting to search user with the number of {} inside the db", number);
        //check if the User is inside the db
        List<User> userList = userRepository.findAllByNumber(number);
        if (userList.isEmpty()) {
            throw new NotFoundException("No users found with the number: " + number);
        }

        LOGGER.info("GET-Request was succesful for every user with the number {}", number);
        return createListUserDTO(userList); //retrun the DTO 
    }


    //just one User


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
   
    //TODO add this function / refotore
    /* 
    public String getPasswordById(int id) throws NotFoundException, Exception {
        try {
            User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found with Id: " + id));
    
            String password = user.getPassword();
            if (password == null) throw new NotFoundException("Password is null");
            return password;
    
        } catch (NotFoundException e) { 
            e.printStackTrace();
            throw new NotFoundException("User does not have a password");
        } catch (Exception e) {
            e.printStackTrace();
            throw new Exception("Unknown Error while fetching the password of the User");
        }
    }
    */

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

     //mapping from DTO TO USER for DB 
     private UserDTO createUserDTO(User userEnitiy) {
        return new UserDTO()
        .setFirstname(userEnitiy.getFirstname())
        .setLastname(userEnitiy.getLastname())
        .setAge(userEnitiy.getAge())
        .setBirthday(userEnitiy.getBirthday())
        .setNumber(userEnitiy.getNumber())
        .setPassword(userEnitiy.getPassword()) 
        .setEmail(userEnitiy.getEmail())
        .setNotes(userEnitiy.getNotes()); 
    }

      //mapping from dto to user 
      private User createUser(UserDTO userDTO) {
        return new User()
        .setFirstname(userDTO.getFirstname())
        .setLastname(userDTO.getLastname())
        .setAge(userDTO.getAge())
        .setBirthday(userDTO.getBirthday())
        .setNumber(userDTO.getNumber())
        .setPassword(userDTO.getPassword()) 
        .setEmail(userDTO.getEmail())
        .setNotes(userDTO.getNotes()); 
    }

     private List<UserDTO> createListUserDTO(List<User> userListEntity) {
        List<UserDTO> usersFriendListDtos = userListEntity.stream()
            .map(user -> this.createUserDTO(user))
            .collect(Collectors.toList());
        return usersFriendListDtos; 
    }

     public UserDTO getLastNameById(Integer id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getLastNameById'");
     }

}
