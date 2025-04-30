package de.fhms.sweng.contactlist.model.Services;

import java.rmi.server.ExportException;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;
import de.fhms.sweng.contactlist.model.FriendList;
import de.fhms.sweng.contactlist.model.Notfications;
import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.model.ExceptionModel.NotFoundException;
import de.fhms.sweng.contactlist.model.ExceptionModel.NotUpdatedExpetion;
import de.fhms.sweng.contactlist.model.ExceptionModel.UserAlreadyExisits;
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
            throw new NotFoundException("User not found inside the db"); }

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
    public void deleteUserById(int id) throws NotFoundException {
        LOGGER.trace("Started deleteUserById for user ID {}", id);
        //TODO delete User from Notfications asynchron communicate with the other classes and delete the user from there as well
        
        //check if user exists in the db 
        if (!userRepository.existsById(id)) throw new NotFoundException("User was not found inside DB");
        LOGGER.info("Attempting to delete user with ID {}", id);
        //delete User
        userRepository.deleteById(id);
        LOGGER.info("Successfully deleted user with ID {}", id);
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
    public User getOneUserById(int id) throws NotFoundException {
        LOGGER.trace("Started getOneUserById for user ID {}", id);
        //seachers the User from the db
        LOGGER.info("Attempting to search user with ID {} inside the db", id);
            return userRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("User with id " + id + " was not found after update inside the db")); //if the user is not found in the DB
    }
    
    /**
     * Retrieves all users from the database.
     *
     * @return A list of all users.
     */
    public List<User> getAllUsers() {
        LOGGER.info("Fetching all users from the database");
        return userRepository.findAll();
    } //TODO REFOCTORE THIS METHOD
    
    /**
     *  searches the firstname from the Id of the User 
     * @param id the id of the user
     * @return the firstname
     * @throws NotFoundException when the User is not found in the db
     * @throws Exception for unecceptet db errors, so for general errors ex. DataAccessException, ConstraintViolationException, JpaSystemException, IllegalArgumentException ...
     */
    public String getFirstNameById(int id) throws NotFoundException {
        LOGGER.trace("started getFristNameById");
        
        LOGGER.info("Attempting to search user with ID {} inside the db", id);
        //check if the User is inside the db
        User user = userRepository.findById(id) //man holt sich den User zunächst von Rep, macht also n Db aufruf
        .orElseThrow(() -> new NotFoundException("User not found iside the DB with id: " + id)); //wirft sofort error wenn die db nichts finded

        //if the first name is null und checkt dann halt (duh?!)
        String fn = user.getFirstname(); 
        if (fn == null) throw new NotFoundException("User firstname was not found inside the DB"); 

        LOGGER.info("GET-Request of Firstname of the User succesful with ID {}", user.getId());
        return user.getFirstname(); //retrun the firstname

    }

    /**
     * Retrieves the last name of a user by their ID.
     *
     * @param id The ID of the user.
     * @return The last name of the user.
     * @throws NotFoundException If the user or their last name is not found in the database.
     * @throws Exception For unexpected database errors.
     */
    public String getLastNameById(int id) throws NotFoundException {
        LOGGER.trace("Started getLastNameById for user ID {}", id);

        LOGGER.info("Attempting to search user with ID {} inside the db", id);
        User user = userRepository.findById(id)
        .orElseThrow(() -> new NotFoundException("User was not found inside the DB with id: " + id)); //throws error if the user was not found in db

        //if the first name is null und checkt dann halt (duh?!)
        String ln = user.getLastname();
        if (ln == null) throw new NotFoundException("User lastname of the user was not found inside the DB");

        LOGGER.info("GET-Request of Lastname of the User successful with ID {}", id);
        return user.getLastname();
       
    }
    
    /**
     * Retrieves the full name of a user by their ID.
     *
     * @param id The ID of the user.
     * @return The full name of the user.
     * @throws NotFoundException If the user or their first/last name is not found in the database.
     * @throws Exception For unexpected database errors.
     */
    public String getFullnameById(int id) throws NotFoundException {
        LOGGER.trace("Started getLastNameById for user ID {}", id);
        
        //acts sort a helpmethods 
        LOGGER.info("Attempting to search for the first and lastname of the user with ID {} inside the db", id);
        String fm = userService.getFirstNameById(id);
        String ln = userService.getLastNameById(id);
        return fm + " " + ln; 
    }
     
    /**
     * Retrieves the age of a user by their ID.
     *
     * @param id The ID of the user.
     * @return The age of the user.
     * @throws NotFoundException If the user or their age is not found in the database.
     * @throws Exception For unexpected database errors.
     */
    public int getAgeById(int id) throws NotFoundException {
        LOGGER.trace("Started getAgeById for user ID {}", id);

        LOGGER.info("Attempting to search user with ID {} inside the db", id);
        User user = userRepository.findById(id)
        .orElseThrow(() -> new NotFoundException("Users age was not found inside the DB with Id: "+ id));

        //get age and retruns it
        int age = user.getAge();
        LOGGER.info("GET-Request of Age of the User successful with ID {}", id);
        return age;
    }   

    /**
     * Retrieves the birthday of a user by their ID.
     *
     * @param id The ID of the user.
     * @return The birthday of the user.
     * @throws NotFoundException If the user or their birthday is not found in the database.
     * @throws Exception For unexpected database errors.
     */
    public String getBrithdayById(int id) throws NotFoundException {
        LOGGER.trace("Started getBrithdayById for user ID {}", id);
        
        LOGGER.info("Attempting to search user with ID {} inside the db", id);
        User user = userRepository.findById(id)
        .orElseThrow(() -> new NotFoundException("User was not found inside the DB with Id: "+ id));

        //gets bd from user
        String bd = user.getBirthday();
        if(bd == null) throw new NotFoundException("The users birthday was not found inside the DB ");

        //retruns the Uses Birthday
        LOGGER.info("GET-Request of Birthday of the User successful with ID {}", id);
        return bd;
    }

    /**
     * Retrieves the phone number of a user by their ID.
     *
     * @param id The ID of the user.
     * @return The phone number of the user.
     * @throws NotFoundException If the user or their phone number is not found in the database.
     * @throws Exception For unexpected database errors.
     */
    public String getNumberById(int id) throws NotFoundException {

        LOGGER.info("Attempting to search user with ID {} inside the db", id);
        User user = userRepository.findById(id)
        .orElseThrow(() -> new NotFoundException("User was not found inside the DB with Id: " + id));
    
        String number = user.getNumber();
        if (number == null) throw new NotFoundException("The users number was not found inside the DB");
        LOGGER.info("GET-Request of Birthday of the User successful with ID {}", id);
        return number;
    }
    
    /**
     * Retrieves the Email of a user by their ID.
     *
     * @param id The ID of the user.
     * @return The updated email.
     * @throws NotFoundException If the user or their Email is not found in the database.
     * @throws Exception For unexpected database errors.
     */
    public String getEmailById(int id) throws NotFoundException {
    LOGGER.trace("Started getBrithdayById for user ID {}", id);

        LOGGER.info("Attempting to search user with ID {} inside the db", id);        
        User user = userRepository.findById(id)
        .orElseThrow(() -> new NotFoundException("User was not found inside the DB with Id: " + id));
    
        String email = user.getEmail();
        if (email == null) throw new NotFoundException("Email was not found inside the DB");
        LOGGER.info("GET-Request of email of the User successful with ID {}", id);
        return email;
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
    public String getNotesById(Integer id) throws Exception {
    LOGGER.trace("Started getBrithdayById for user ID {}", id);

        LOGGER.info("Attempting to search user with ID {} inside the db", id);   
        User user = userRepository.findById(id)
        .orElseThrow(() -> new NotFoundException("Users Notes was not found inside the DB with Id: " + id));

        LOGGER.info("GET-Request of Birthd of the User successful with ID {}", id);
        //notes are allowed to be null or empty
        String notes = user.getNotes();
        return notes;
    }

    //update Sachen !!   //update Sachen !!  //update Sachen !!  //update Sachen !!  //update Sachen !!  //update Sachen !!
    //update Sachen !!   //update Sachen !!  //update Sachen !!  //update Sachen !!  //update Sachen !!  //update Sachen !!
    //update Sachen !!   //update Sachen !!  //update Sachen !!  //update Sachen !!  //update Sachen !!  //update Sachen !!
    //update Sachen !!   //update Sachen !!  //update Sachen !!  //update Sachen !!  //update Sachen !!  //update Sachen !!
    //update Sachen !!   //update Sachen !!  //update Sachen !!  //update Sachen !!  //update Sachen !!  //update Sachen !!
    //update Sachen !!   //update Sachen !!  //update Sachen !!  //update Sachen !!  //update Sachen !!  //update Sachen !!
    //update Sachen !!   //update Sachen !!  //update Sachen !!  //update Sachen !!  //update Sachen !!  //update Sachen !!

  
    /**
     * find a certain user and change the firstname by changeing the name via a update querry ////
     * für einzelnde Fedler macht es sinn einfach das eben via eines updates zu machen und nicht das aus der db alles zu holen, siehe weitere gedanken dazu bei Notizen.txt
     * @param id the user with the id that gets a new name
     * @param newFristName the new firstname
     * @return the User with the updated name by reqeusting the updated user from the db
     * @throws Exception for unecceptet db errors, so for general errors ex. DataAccessException, ConstraintViolationException, JpaSystemException, IllegalArgumentException ....
     * @throws NotUpdatedExpetion when the db did not updatet the users firstname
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
    public User updateFirstNameByI2d (int id, StringnewFristName) throws Exception, NotUpdatedExpetion {
        LOGGER.info("Attempting to update firstname for user ID {} to {}", id, newFristName);
    //tryed halt wieder ob er auf db zuugreifen kann und fehler werden halt unten gecatched, überprüft dann ob der das geupdetet hat
        try {
           ;
            userRepository.save(user);
            LOGGER.info("Saved new firstname for user ID {} from {] to {}", id, oldName, newFristName);
            return user;
    

//caustch teil eig wie oben einfach        
    } catch (Exception e) {
        LOGGER.error("Failed to update firstname for user ID {}: {}", id, e.getMessage(), e);
        e.printStackTrace();
        throw new Exception(e.toString());
        }
    }   }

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
    public void testUser () {
        User user = new User("Ilyas", "Charrar", 36)
                        .setEmail("ilyas.charrar@test.com");
        user.setEmail("null");
    }

}
