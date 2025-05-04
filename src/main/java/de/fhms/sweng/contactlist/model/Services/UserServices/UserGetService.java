package de.fhms.sweng.contactlist.model.Services.UserServices;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import de.fhms.sweng.contactlist.Inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.model.ExceptionModel.NotFoundException;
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
        User user =  userRepository.findByemail(email);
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
    
    /**
     *  searches the firstname from the Id of the User 
     * @param id the id of the user
     * @return the firstname
     * @throws NotFoundException when the User is not found in the db
     * @throws Exception for unecceptet db errors, so for general errors ex. DataAccessException, ConstraintViolationException, JpaSystemException, IllegalArgumentException ...
     */
    public UserDTO getFirstNameById(int id) throws NotFoundException {
        LOGGER.trace("started getFristNameById");
        
        LOGGER.info("Attempting to search user with ID {} inside the db", id);
        //check if the User is inside the db
        User user = userRepository.findById(id) //man holt sich den User zunächst von Rep, macht also n Db aufruf
        .orElseThrow(() -> new NotFoundException("User not found iside the DB with id: " + id)); //wirft sofort error wenn die db nichts finded

        //if the first name is null und checkt dann halt (duh?!)
        String fn = user.getFirstname(); 
        if (fn == null) throw new NotFoundException("User firstname was not found inside the DB"); 

        LOGGER.info("GET-Request of Firstname of the User succesful with ID {}", user.getId());
        return createUserDTO(user); //retrun the DTO 

    }

    /**
     * Retrieves the last name of a user by their ID.
     *
     * @param id The ID of the user.
     * @return The last name of the user.
     * @throws NotFoundException If the user or their last name is not found in the database.
     * @throws Exception For unexpected database errors.
     */
    public UserDTO getLastNameById(int id) throws NotFoundException {
        LOGGER.trace("Started getLastNameById for user ID {}", id);

        LOGGER.info("Attempting to search user with ID {} inside the db", id);
        User user = userRepository.findById(id)
        .orElseThrow(() -> new NotFoundException("User was not found inside the DB with id: " + id)); //throws error if the user was not found in db

        //if the first name is null und checkt dann halt (duh?!)
        String ln = user.getLastname();
        if (ln == null) throw new NotFoundException("User lastname of the user was not found inside the DB");

        LOGGER.info("GET-Request of Lastname of the User successful with ID {}", id);
        return createUserDTO(user);
       
    }
    
    /**
     * Retrieves the full name of a user by their ID.
     *
     * @param id The ID of the user.
     * @return The full name of the user.
     * @throws NotFoundException If the user or their first/last name is not found in the database.
     * @throws Exception For unexpected database errors.
     */
    public UserDTO getFullnameById(int id) throws NotFoundException {
        LOGGER.trace("Started getLastNameById for user ID {}", id);
        
        //acts sort a helpmethods 
        LOGGER.info("Attempting to search for the first and lastname of the user with ID {} inside the db", id);
        userService.getFirstNameById(id);
        UserDTO user = userService.getLastNameById(id);
        return user;
    }
     
    /**
     * Retrieves the age of a user by their ID.
     *
     * @param id The ID of the user.
     * @return The age of the user.
     * @throws NotFoundException If the user or their age is not found in the database.
     * @throws Exception For unexpected database errors.
     */
    public UserDTO getAgeById(int id) throws NotFoundException {
        LOGGER.trace("Started getAgeById for user ID {}", id);

        LOGGER.info("Attempting to search user with ID {} inside the db", id);
        User user = userRepository.findById(id)
        .orElseThrow(() -> new NotFoundException("Users age was not found inside the DB with Id: "+ id));

        LOGGER.info("GET-Request of Age of the User successful with ID {}", id);
        return createUserDTO(user);
    }   

    /**
     * Retrieves the birthday of a user by their ID.
     *
     * @param id The ID of the user.
     * @return The birthday of the user.
     * @throws NotFoundException If the user or their birthday is not found in the database.
     * @throws Exception For unexpected database errors.
     */
    public UserDTO getBrithdayById(int id) throws NotFoundException {
        LOGGER.trace("Started getBrithdayById for user ID {}", id);
        
        LOGGER.info("Attempting to search user with ID {} inside the db", id);
        User user = userRepository.findById(id)
        .orElseThrow(() -> new NotFoundException("User was not found inside the DB with Id: "+ id));

        //gets bd from user
        String bd = user.getBirthday();
        if(bd == null) throw new NotFoundException("The users birthday was not found inside the DB ");

        //retruns the Uses Birthday
        LOGGER.info("GET-Request of Birthday of the User successful with ID {}", id);
        return createUserDTO(user);
    }

    /**
     * Retrieves the phone number of a user by their ID.
     *
     * @param id The ID of the user.
     * @return The phone number of the user.
     * @throws NotFoundException If the user or their phone number is not found in the database.
     * @throws Exception For unexpected database errors.
     */
    public UserDTO getNumberById(int id) throws NotFoundException {

        LOGGER.info("Attempting to search user with ID {} inside the db", id);
        User user = userRepository.findById(id)
        .orElseThrow(() -> new NotFoundException("User was not found inside the DB with Id: " + id));
    
        String number = user.getNumber();
        if (number == null) throw new NotFoundException("The users number was not found inside the DB");
        LOGGER.info("GET-Request of Birthday of the User successful with ID {}", id);
        return createUserDTO(user);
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

}
