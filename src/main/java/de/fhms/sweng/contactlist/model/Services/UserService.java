package de.fhms.sweng.contactlist.model.Services;

import java.rmi.server.ExportException;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.FriendList;
import de.fhms.sweng.contactlist.model.Notfications;
import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.model.ExceptionModel.*;
import de.fhms.sweng.contactlist.outbound.UserRepository;
import jakarta.persistence.EntityNotFoundException;

@Service
public class UserService {

    private final Logger LOGGER = LoggerFactory.getLogger(getClass());
    
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserService userService;

    //POST AND DELETE METHODS //POST AND DELETE METHODS  //POST AND DELETE METHODS  //POST AND DELETE METHODS  //POST AND DELETE METHODS 
     //POST AND DELETE METHODS  //POST AND DELETE METHODS  //POST AND DELETE METHODS  //POST AND DELETE METHODS  //POST AND DELETE METHODS 
      //POST AND DELETE METHODS  //POST AND DELETE METHODS  //POST AND DELETE METHODS  //POST AND DELETE METHODS  //POST AND DELETE METHODS 
       //POST AND DELETE METHODS  //POST AND DELETE METHODS  //POST AND DELETE METHODS  //POST AND DELETE METHODS  //POST AND DELETE METHODS 
        //POST AND DELETE METHODS  //POST AND DELETE METHODS  //POST AND DELETE METHODS  //POST AND DELETE METHODS  //POST AND DELETE METHODS 
    
    /**
     * Creates a new User. If the user is already in the db it throws a new UserAleradyExitits expetion and does NOT UPDATE the User!!
     * For Update please use the spefic Update method 
     * @param user
     * @throws NotFoundException
     * @throws UserAlreadyExisits
     */ 
    //TODO ADD JWT 
    public void registerUser(User user) throws NotFoundException, UserAlreadyExisits{
        //if given User is null
        if (user == null)  {
            LOGGER.error("The given User is null");
            throw new NotFoundException("User not Found, the User is null"); }

        //if User is already existing 
        //example.of(user) => erstellt ein Query by example ---> sucht das Objekt mit allen nicht null feldern als Filter 
        //--> Also wenn man z.B nur den Vorname hat, wird das für die Suche verwendet
        if (userRepository.exists(Example.of(user))) throw new UserAlreadyExisits("User already exists"); //problem maybe ? => was ist wenn alles gleich ist, woran macht man dann unterschied?
        
        //save User
        userRepository.save(user);
        LOGGER.info("User with ID {} has been saved successfully", user.getId());
    }

    //TODO ADD JWT 
    public User loginUser(User user) throws NotFoundException, UserAlreadyExisits{
        //TODO
        return null;
    }

    /**
     * Deletes a User. If the user is was not found in the db then it throws a new NotFoundExpetion. If the User Exisits it will be deleted.
     *
     * @param user that should be deleted
     * @throws NotFoundException when the user is not found in the db
     * @throws Exception for unecceptet db errors, so for general errors ex. DataAccessException, ConstraintViolationException, JpaSystemException, IllegalArgumentException ...
     */ 
    //TODO ADD JWT 
    public void deleteUserById(int id) throws Exception, NotFoundException {
        LOGGER.trace("Started deleteUserById for user ID {}", id);
        //TODO delete User from Notfications asynchron communicate with the other classes and delete the user from there as well
        LOGGER.info("Attempting to delete user with ID {}", id);
        // if givben Id is null
        //if (id == null) throw new NotFoundException("ID is null");

        //if given User is not in db
        try {
        if (!userRepository.existsById(id)) throw new NotFoundException("User not Found in DB");

        //delete User
        userRepository.deleteById(id);
        LOGGER.info("Successfully deleted user with ID {}", id);
        } catch (NotFoundException e) {
            throw new NotFoundException(e.toString());
        } catch (Exception e) {
            throw new Exception(e.toString()); 
        }

    }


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
    public User getOneUserById(int id) throws Exception {
        try { //seachers the User from the db
            return userRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("User with id " + id + " not found after update.")); //if the user is not found in the DB

        //Catch Teil
        } catch (NotFoundException e) { //wirft sofort error wenn die db nichts finded
            e.printStackTrace();
            throw new NotFoundException(e.toString());
        } catch (Exception e){ 
            e.printStackTrace();
            throw new Exception(e.toString());
        }
    }
    
    /**
     * Retrieves all users from the database.
     *
     * @return A list of all users.
     */
    public List<User> getAllUsers() {
        LOGGER.info("Fetching all users from the database");
        return userRepository.findAll();
    }
    
    /**
     *  searches the firstname from the Id of the User 
     * @param id the id of the user
     * @return the firstname
     * @throws NotFoundException when the User is not found in the db
     * @throws Exception for unecceptet db errors, so for general errors ex. DataAccessException, ConstraintViolationException, JpaSystemException, IllegalArgumentException ...
     */
    public String getFirstNameById(int id) throws NotFoundException, Exception {
        LOGGER.trace("started getFristNameById");
        //tryed erstma ob der User gibt und wenn nix gibt wirf error
        try {
        User user = userRepository.findById(id) //man holt sich den User zunächst von Rep, macht also n Db aufruf
        .orElseThrow(() -> new NotFoundException("User not found with id: " + id)); //wirft sofort error wenn die db nichts finded

        //if the first name is null und checkt dann halt (duh?!)
        String fn = user.getFirstname(); 
        if (fn == null) throw new NotFoundException("User firstname is null"); 
        LOGGER.info("GET-Request of Firstname of the User succesful with ID {}", user.getId());
        return user.getFirstname(); //retrun dann halt das gewünschte objekt

        //wenn error halt zum Catchen
        } catch (NotFoundException e) { //Wird das überhaupt aufgerufen ??, weil das ja nie geworfen werden kann???
            LOGGER.error("GET-Request of Firstname of the User failed with ID {} doenst exisit", id); //zum loggen
            e.printStackTrace();
            throw new NotFoundException(e.toString());
        } catch (Exception e) {
            LOGGER.error("GET-Request of Firstname of the User failed with ID {}" + id, e);
            e.printStackTrace();
            throw new Exception(e.toString());
        }
        
    }

    /**
     * Retrieves the last name of a user by their ID.
     *
     * @param id The ID of the user.
     * @return The last name of the user.
     * @throws NotFoundException If the user or their last name is not found in the database.
     * @throws Exception For unexpected database errors.
     */
    public String getLastNameById(int id) throws NotFoundException, Exception {
        LOGGER.trace("Started getLastNameById for user ID {}", id);
        //tryed erstma ob der User gibt und wenn nix gibt wirf error
        try {
        User user = userRepository.findById(id)
        .orElseThrow(() -> new NotFoundException("User not found with id: " + id)); //wirft sofort error wenn

        //if the first name is null und checkt dann halt (duh?!)
        String fn = user.getLastname();
        if (fn == null) throw new NotFoundException("User firstname is null");
        LOGGER.info("GET-Request of Lastname of the User successful with ID {}", id);
        return user.getLastname();

        //wenn error halt zum Catchen
        } catch (NotFoundException e) { //Wird das überhaupt aufgerufen ??, weil das ja nie geworfen werden kann???
            LOGGER.error("GET-Request of Lastname of the User failed with ID {}: {}", id, e.getMessage(), e);
            e.printStackTrace();
            throw new NotFoundException("User does not have a Lastname");
        } catch (Exception e) {
            LOGGER.error("Unexpected error occurred while fetching lastname for user ID {}: {}", id, e.getMessage(), e);
            e.printStackTrace();
            throw new Exception("Unknown Error while fetching lastname of the User");
        }
       
    }
    
    /**
     * Retrieves the full name of a user by their ID.
     *
     * @param id The ID of the user.
     * @return The full name of the user.
     * @throws NotFoundException If the user or their first/last name is not found in the database.
     * @throws Exception For unexpected database errors.
     */
    public String getFullnameById(int id) throws NotFoundException, Exception {

        //ruft halt intern die Methoden auf nh 
       try {
        String fm = userService.getFirstNameById(id);
        String ln = userService.getLastNameById(id);
        return fm + " " + ln; 

        // catch teil eig wie oben nh 
       } catch (NotFoundException e) { 
        e.printStackTrace();
        throw new NotFoundException("User does not have a Fristname or lastname");
    } catch (Exception e) {
        e.printStackTrace();
        throw new Exception("Unknown Error while fetching the fullname of the User");
    }

    }
     
    /**
     * Retrieves the age of a user by their ID.
     *
     * @param id The ID of the user.
     * @return The age of the user.
     * @throws NotFoundException If the user or their age is not found in the database.
     * @throws Exception For unexpected database errors.
     */
    public int getAgeById(int id) throws NotFoundException, Exception {
        LOGGER.trace("Started getAgeById for user ID {}", id);
        //find User via der Id und throwed halt ne Expcetion bei nem Fehler 
        try {
            User user = userRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("User not found with Id: "+ id));

        //get FrindList and validdate
            int age = user.getAge();

            LOGGER.info("GET-Request of Age of the User successful with ID {}", id);
            return age;

        //Catch teil 
        } catch (NotFoundException e) { 
            LOGGER.error("GET-Request of Age of the User failed with ID {}: {}", id, e.getMessage(), e);
            e.printStackTrace();
            throw new NotFoundException("User does not have an age");
        } catch (Exception e) {
            LOGGER.error("Unexpected error occurred while fetching age for user ID {}: {}", id, e.getMessage(), e);
            e.printStackTrace();
            throw new Exception("Unknown Error while fetching age of the User");
        }

    }   

    /**
     * Retrieves the birthday of a user by their ID.
     *
     * @param id The ID of the user.
     * @return The birthday of the user.
     * @throws NotFoundException If the user or their birthday is not found in the database.
     * @throws Exception For unexpected database errors.
     */
    public String getBrithdayById(int id) throws NotFoundException, Exception {
        LOGGER.trace("Started getBrithdayById for user ID {}", id);
        //find User via der Id und throwed halt ne Expcetion bei nem Fehler 
        try {
            User user = userRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("User not found with Id: "+ id));

        //hotl sich den GebB
            String bd = user.getBirthday();
            if(bd == null) throw new NotFoundException("Birthday is null");
            LOGGER.info("GET-Request of Birthday of the User successful with ID {}", id);
            return bd;

        //Catch teil 
        } catch (NotFoundException e) { 
            LOGGER.error("GET-Request of Birthday of the User failed with ID {}: {}", id, e.getMessage(), e);
            e.printStackTrace();
            throw new NotFoundException("User does not have a birthday");
        } catch (Exception e) {
            LOGGER.error("Unexpected error occurred while fetching birthday for user ID {}: {}", id, e.getMessage(), e);
            e.printStackTrace();
            throw new Exception("Unknown Error while fetching birthday of the User");
        }

    }

    /**
     * Retrieves the phone number of a user by their ID.
     *
     * @param id The ID of the user.
     * @return The phone number of the user.
     * @throws NotFoundException If the user or their phone number is not found in the database.
     * @throws Exception For unexpected database errors.
     */
    public String getNumberById(int id) throws NotFoundException, Exception {
        try {
            User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found with Id: " + id));
    
            String number = user.getNumber();
            if (number == null) throw new NotFoundException("Number is null");
            return number;
    
        } catch (NotFoundException e) { 
            e.printStackTrace();
            throw new NotFoundException("User does not have a number");
        } catch (Exception e) {
            e.printStackTrace();
            throw new Exception("Unknown Error while fetching the number of the User");
        }
    }
    
    /**
     * Retrieves the Email of a user by their ID.
     *
     * @param id The ID of the user.
     * @return The updated email.
     * @throws NotFoundException If the user or their Email is not found in the database.
     * @throws Exception For unexpected database errors.
     */
    public String getEmailById(int id) throws NotFoundException, Exception {
        try {
            User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found with Id: " + id));
    
            String email = user.getEmail();
            if (email == null) throw new NotFoundException("Email is null");
            return email;
    
        } catch (NotFoundException e) { 
            LOGGER.error("NotFoundException occurred while fetching email for user ID {}: {}", id, e.getMessage(), e);
            throw new NotFoundException("User does not have an email");
        } catch (Exception e) {
            LOGGER.error("Unexpected error occurred while fetching email for user ID {}: {}", id, e.getMessage(), e);
            throw new Exception(e.toString());
        }
    }
   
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
    public String getNotesById(Integer id) throws Exception {
        try {
            User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found with Id: " + id));

            //notes are allowed to be null
            String notes = user.getNotes();
            return notes;
    
        } catch (NotFoundException e) { 
            LOGGER.error("NotFoundException occurred while fetching notes for user ID {}: {}", id, e.getMessage(), e);
            throw new NotFoundException("User does not have any Notes");
        } catch (Exception e) {
            LOGGER.error("Unexpected error occurred while fetching notes for user ID {}: {}", id, e.getMessage(), e);
            throw new Exception(e.toString());
        }
    }

    //update Sachen !!   //update Sachen !!  //update Sachen !!  //update Sachen !!  //update Sachen !!  //update Sachen !!
    //update Sachen !!   //update Sachen !!  //update Sachen !!  //update Sachen !!  //update Sachen !!  //update Sachen !!
    //update Sachen !!   //update Sachen !!  //update Sachen !!  //update Sachen !!  //update Sachen !!  //update Sachen !!
    //update Sachen !!   //update Sachen !!  //update Sachen !!  //update Sachen !!  //update Sachen !!  //update Sachen !!
    //update Sachen !!   //update Sachen !!  //update Sachen !!  //update Sachen !!  //update Sachen !!  //update Sachen !!
    //update Sachen !!   //update Sachen !!  //update Sachen !!  //update Sachen !!  //update Sachen !!  //update Sachen !!
    //update Sachen !!   //update Sachen !!  //update Sachen !!  //update Sachen !!  //update Sachen !!  //update Sachen !!


    /**
     * updates a user 
     * @param id
     * @param updatedUser
     * @throws Exception
     */
    public void updateUser(int id, User updatedUser) throws Exception {
    try {
    User existingUser = userRepository.findById(id)
        .orElseThrow(() -> new NotFoundException("User not found with id: " + id));

    // Optionales Mapping (nur wenn Werte gesetzt sind)
    if (updatedUser.getFirstname() != null) existingUser.setFirstname(updatedUser.getFirstname());
    if (updatedUser.getLastname() != null) existingUser.setLastname(updatedUser.getLastname());
    if (updatedUser.getEmail() != null) existingUser.setEmail(updatedUser.getEmail());
    if (updatedUser.getNumber() != null) existingUser.setNumber(updatedUser.getNumber());
    if (updatedUser.getAge() == 0) existingUser.setAge(updatedUser.getAge());
    if (updatedUser.getBirthday() != null) existingUser.setBirthday(updatedUser.getBirthday());
    if (updatedUser.getNotes() != null) existingUser.setNotes(updatedUser.getNotes());

    userRepository.save(existingUser);
    } catch (Exception e) {
        LOGGER.error("Failed to update firstname for user ID {}: {}", id, e.getMessage(), e);
        e.printStackTrace();
        throw new Exception(e.toString());
        }
}
  
    /**
     * find a certain user and change the firstname by changeing the name via a update querry ////
     * für einzelnde Fedler macht es sinn einfach das eben via eines updates zu machen und nicht das aus der db alles zu holen, siehe weitere gedanken dazu bei Notizen.txt
     * @param id the user with the id that gets a new name
     * @param newFristName the new firstname
     * @return the User with the updated name by reqeusting the updated user from the db
     * @throws Exception for unecceptet db errors, so for general errors ex. DataAccessException, ConstraintViolationException, JpaSystemException, IllegalArgumentException ....
     * @throws NotUpdatedExpetion when the db did not updatet the users firstname
     *
     */
    public User updateFirstNameById (int id, String newFristName) throws Exception, NotUpdatedExpetion {
        LOGGER.info("Attempting to update firstname for user ID {} to {}", id, newFristName);
    //tryed halt wieder ob er auf db zuugreifen kann und fehler werden halt unten gecatched, überprüft dann ob der das geupdetet hat
        try {
            int changedStatus = userRepository.updateFirstNameById(id, newFristName);
            if (changedStatus == 0) throw new NotUpdatedExpetion("Firstname was not updatet of the User with id: " + id); //wenn das 0 ist, dann hat er nichts geändert
            LOGGER.info("Successfully updated firstname for user ID {}", id);
            return userRepository.findById(id)
            .orElseThrow(() -> new Exception("User with id " + id + " not found after update.")); //wenn er aus der db den User NICHT findet

//catch teil eig wie oben einfach        
    } catch (Exception e) {
        LOGGER.error("Failed to update firstname for user ID {}: {}", id, e.getMessage(), e);
        e.printStackTrace();
        throw new Exception(e.toString());
        }
    }

     /**
     * find a certain user and change the firstname by changeing the name via a update querry ////
     * für einzelnde Fedler macht es sinn einfach das eben via eines updates zu machen und nicht das aus der db alles zu holen, siehe weitere gedanken dazu bei Notizen.txt
     * @param id the user with the id that gets a new name
     * @param newFristName the new firstname
     * @return the User with the updated name by reqeusting the updated user from the db
     * @throws Exception for unecceptet db errors, so for general errors ex. DataAccessException, ConstraintViolationException, JpaSystemException, IllegalArgumentException ....
     * @throws NotUpdatedExpetion when the db did not updatet the users firstname
     *
     */
    public User updateFirstNameById2(int id, String newFristName) throws Exception, NotUpdatedExpetion {
        LOGGER.info("Attempting to update firstname for user ID {} to {}", id, newFristName);
    //tryed halt wieder ob er auf db zuugreifen kann und fehler werden halt unten gecatched, überprüft dann ob der das geupdetet hat
        try {
            User user =  userRepository.findById(id)
            .orElseThrow(() -> new Exception("User with id " + id + " not found after update.")); //wenn er aus der db den User NICHT findet
            
            String oldName = user.getFirstname();
            user.setFirstname(newFristName);
            userRepository.save(user);
            LOGGER.info("Saved new firstname for user ID {} from {] to {}", id, oldName, newFristName);
            return user;
            
//catch teil eig wie oben einfach        
    } catch (Exception e) {
        LOGGER.error("Failed to update firstname for user ID {}: {}", id, e.getMessage(), e);
        e.printStackTrace();
        throw new Exception(e.toString());
        }
    }

    /**
     * find a certain user and change the lastname by changeing the name via a update querry ////
     * für einzelnde Fedler macht es sinn einfach das eben via eines updates zu machen und nicht das aus der db alles zu holen, siehe weitere gedanken dazu bei Notizen.txt
     * @param id the user with the id that gets a new name
     * @param newFristName the new firstname
     * @return the User with the updated name by reqeusting the updated user from the db
     * @throws Exception for unecceptet db errors, so for general errors ex. DataAccessException, ConstraintViolationException, JpaSystemException, IllegalArgumentException ....
     * @throws NotUpdatedExpetion when the db did not updatet the users firstname
     *
     */
    public User updateLastNameById (int id, String newLastName) throws Exception, NotUpdatedExpetion {
        LOGGER.info("Attempting to update lastname for user ID {} to {}", id, newLastName);
        try {
            int changedStatus = userRepository.updateLastNameById(id, newLastName);
            if (changedStatus == 0) throw new NotUpdatedExpetion("Lastname was not updatet of the User with id: " + id);
            LOGGER.info("Successfully updated lastname for user ID {}", id);
            return userRepository.findById(id)
            .orElseThrow(() -> new Exception("User with id " + id + " not found after update.")); //wenn er aus der db den User NICHT findet

//catch teil eig wie oben einfach        
    } catch (Exception e) {
        LOGGER.error("Failed to update lastname for user ID {}: {}", id, e.getMessage(), e);
        e.printStackTrace();
        throw new Exception(e.toString());
        }
    }

    /**
     * find a certain user and change the firstname and lastname by changeing the name via a update querry ////
     * für einzelnde Fedler macht es sinn einfach das eben via eines updates zu machen und nicht das aus der db alles zu holen, siehe weitere gedanken dazu bei Notizen.txt
     * @param id the user with the id that gets a new name
     * @param newFristName the new firstname
     * @param newLastName the new Lastname
     * @return the User with the updated name by reqeusting the updated user from the db
     * @throws Exception for unecceptet db errors, so for general errors ex. DataAccessException, ConstraintViolationException, JpaSystemException, IllegalArgumentException ....
     * @throws NotUpdatedExpetion when the db did not updatet the users firstname
     * //tryed indem er auf die Methoden einzeld zugreift und im Fehlerfall eine expetion wirft 

     */
    public User updateFullNameById (int id, String newFirstName, String newLastName) throws Exception, NotUpdatedExpetion {
//tryed indem er auf die Methoden einzeld zugreift und im Fehlerfall eine expetion wirft 
        try {
            updateFirstNameById(id, newFirstName);
            updateLastNameById(id, newLastName);
            return userRepository.findById(id)
            .orElseThrow(() -> new Exception("User with id " + id + " not found after update.")); //wenn er aus der db den User NICHT findet

//catch teil eig wie oben einfach        
    } catch (Exception e) {
        e.printStackTrace();
        throw new Exception(e.toString());
        }
    }

    /**
     * find a certain user and change the age by changeing the age via a update querry ////
     * für einzelnde Fedler macht es sinn einfach das eben via eines updates zu machen und nicht das aus der db alles zu holen, siehe weitere gedanken dazu bei Notizen.txt
     * @param id the user with the id that gets a new name
     * @param age the new age of the user
     * @return the User with the updated age by reqeusting the updated user from the db
     * @throws Exception for unecceptet db errors, so for general errors ex. DataAccessException, ConstraintViolationException, JpaSystemException, IllegalArgumentException ....
     * @throws NotUpdatedExpetion when the db did not updatet the users firstname
     *
     */
    public User updateAgeById //tryed halt wieder ob er auf db zuugreifen kann und fehler werden halt unten gecatched, überprüft dann ob der das geupdetet hat
(int id, int newAge) throws Exception, NotUpdatedExpetion {
        LOGGER.info("Attempting to update age for user ID {} to {}", id, newAge);
//tryed halt wieder ob er auf db zuugreifen kann und fehler werden halt unten gecatched, überprüft dann ob der das geupdetet hat
        try {
            int changedStatus = userRepository.updateAgeById(id, newAge);
            if (changedStatus == 0) throw new NotUpdatedExpetion("age was not updatet of the User with id: " + id); //wenn das 0 ist, dann hat er nichts geändert
            LOGGER.info("Successfully updated age for user ID {}", id);
            return userRepository.findById(id)
            .orElseThrow(() -> new Exception("User with id " + id + " not found after update."));

    } catch (Exception e) {
        LOGGER.error("Failed to update age for user ID {}: {}", id, e.getMessage(), e);
        e.printStackTrace();
        throw new Exception(e.toString());
        }
    }


    /**
     * find a certain user and change the birthday by changeing the birthday via a update querry ////
     * für einzelnde Fedler macht es sinn einfach das eben via eines updates zu machen und nicht das aus der db alles zu holen, siehe weitere gedanken dazu bei Notizen.txt
     * @param id the user with the id that gets a new name
     * @param newBrithday the new brithday of the user
     * @return the User with the updated brithday by reqeusting the updated user from the db
     * @throws Exception for unecceptet db errors, so for general errors ex. DataAccessException, ConstraintViolationException, JpaSystemException, IllegalArgumentException ....
     * @throws NotUpdatedExpetion when the db did not updatet the users firstname
     */
    public User updateBirthdayById (int id, String newBirthday) throws Exception, NotUpdatedExpetion {
        LOGGER.info("Attempting to update birthday for user ID {} to {}", id, newBirthday);
//tryed halt wieder ob er auf db zuugreifen kann und fehler werden halt unten gecatched, überprüft dann ob der das geupdetet hat
        try {
            int changedStatus = userRepository.updateBirthdayById(id, newBirthday);
            if (changedStatus == 0) throw new NotUpdatedExpetion("age was not updatet of the User with id: " + id); //wenn das 0 ist, dann hat er nichts geändert
            LOGGER.info("Successfully updated birthday for user ID {}", id);
            return userRepository.findById(id)
            .orElseThrow(() -> new Exception("User with id " + id + " not found after update."));

//catch teil eig wie oben einfach        
    } catch (Exception e) {
        LOGGER.error("Failed to update birthday for user ID {}: {}", id, e.getMessage(), e);
        e.printStackTrace();
        throw new Exception(e.toString());
        }
    }


    /**
     * find a certain user and change the number by changeing the number via a update querry ////
     * für einzelnde Fedler macht es sinn einfach das eben via eines updates zu machen und nicht das aus der db alles zu holen, siehe weitere gedanken dazu bei Notizen.txt
     * @param id the user with the id that gets a new name
     * @param newNumber the new Numbe of the user
     * @return the User with the updated age by reqeusting the updated user
     * @throws Exception for unecceptet db errors, so for general errors ex. DataAccessException, ConstraintViolationException, JpaSystemException, IllegalArgumentException ....
     * @throws NotUpdatedExpetion when the db did not updatet the users firstname
     */
    public User updateNumberById (int id, String NewNumber) throws Exception, NotUpdatedExpetion {
        LOGGER.info("Attempting to update number for user ID {} to {}", id, NewNumber);
//tryed halt wieder ob er auf db zuugreifen kann und fehler werden halt unten gecatched, überprüft dann ob der das geupdetet hat
        try {
            int changedStatus = userRepository.updateNumberById(id, NewNumber);
            if (changedStatus == 0) throw new NotUpdatedExpetion("age was not updatet of the User with id: " + id); //wenn das 0 ist, dann hat er nichts geändert
            LOGGER.info("Successfully updated number for user ID {}", id);
            return userRepository.findById(id)
            .orElseThrow(() -> new Exception("User with id " + id + " not found after update."));

//catch teil eig wie oben einfach        
    } catch (Exception e) {
        LOGGER.error("Failed to update number for user ID {}: {}", id, e.getMessage(), e);
        e.printStackTrace();
        throw new Exception(e.toString());
        }
    }

    /**
     * find a certain user and change the Email by changeing the Email via a update querry ////
     * für einzelnde Fedler macht es sinn einfach das eben via eines updates zu machen und nicht das aus der db alles zu holen, siehe weitere gedanken dazu bei Notizen.txt
     * @param id the user with the id that gets a new name
     * @param newEmail the new brithday of the user
     * @return the User with the updated age by reqeusting the updated user
     * @throws Exception for unecceptet db errors, so for general errors ex. DataAccessException, ConstraintViolationException, JpaSystemException, IllegalArgumentException ....
     * @throws NotUpdatedExpetion when the db did not updatet the users firstname
//tryed halt wieder ob er auf db zuugreifen kann und fehler werden halt unten gecatched, überprüft dann ob der das geupdetet hat
     */
    public User updateEmailById (int id, String NewEmail) throws Exception, NotUpdatedExpetion {
        LOGGER.info("Attempting to update email for user ID {} to {}", id, NewEmail);
//tryed halt wieder ob er auf db zuugreifen kann und fehler werden halt unten gecatched, überprüft dann ob der das geupdetet hat
        try {
            int changedStatus = userRepository.updateEmailById(id, NewEmail);
            if (changedStatus == 0) throw new NotUpdatedExpetion("age was not updatet of the User with id: " + id); //wenn das 0 ist, dann hat er nichts geändert
            LOGGER.info("Successfully updated email for user ID {}", id);
            return userRepository.findById(id)
            .orElseThrow(() -> new Exception("User with id " + id + " not found after update."));

    } catch (Exception e) {
        LOGGER.error("Failed to update email for user ID {}: {}", id, e.getMessage(), e);
        e.printStackTrace();
        throw new Exception(e.toString());
        }
    }

    public User updateNotesById(Integer id, String newNotes) throws Exception {
        LOGGER.info("Attempting to update Notes for user ID {} to {}", id, newNotes);
        try {
            int changedStatus = userRepository.updateNotesById(id, newNotes);
            if (changedStatus == 0) throw new NotUpdatedExpetion("Notes was not updatet of the User with id: " + id);
            LOGGER.info("Successfully updated Notes for user ID {}", id);
            return userRepository.findById(id)
            .orElseThrow(() -> new Exception("User with id " + id + " not found after update.")); //wenn er aus der db den User NICHT findet

//catch teil eig wie oben einfach        
    } catch (Exception e) {
        LOGGER.error("Failed to update Notes for user ID {}: {}", id, e.getMessage(), e);
        e.printStackTrace();
        throw new Exception(e.toString());
        }
    }

    //TODO REGEISTER 
    //TODO CHANGE PW
    //TODO ANMELDUEN


    //test ding
    /*public void testUser () {
        User user = new User("Ilyas", "Charrar", 36)
                        .setEmail("ilyas.charrar@test.com");
        user.setEmail("null");
    }*/

}
