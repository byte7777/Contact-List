package de.fhms.sweng.contactlist.model.Services.UserServices;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.EventPublisher.EventType;
import de.fhms.sweng.contactlist.model.EventPublisher.Outbox.OutboxEventService;
import de.fhms.sweng.contactlist.model.EventPublisher.PayloadInformationEvent;
import de.fhms.sweng.contactlist.model.Exception.NotFoundException;
import de.fhms.sweng.contactlist.model.Exception.NotUpdatedExpetion;
import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.outbound.UserRepository;
import jakarta.annotation.Generated;
import jakarta.transaction.Transactional;

/**
 * Service for updating user information.
 * Provides methods to update individual user fields such as first name, last name, age, birthday,
 * phone number, email, and notes. Handles validation for each field and publishes update events.
 * Supports mapping between User entities and UserDTOs.
 */
@Service
@Transactional
public class UserUpdateService {

    private final Logger LOGGER = LoggerFactory.getLogger(getClass());

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private OutboxEventService eventPublisher ;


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
    public UserDTO updateFirstNameById (int id, String newFristName) throws NotUpdatedExpetion {
        LOGGER.trace("Attempting to update firstname for user ID {} to {}", id, newFristName);
        
        LOGGER.info("Attempting to search user with ID {} inside the db", id);   
        User user = userRepository.findById(id)
        .orElseThrow(() -> new NotFoundException("Users Notes was not found inside the DB with Id: " + id));
        
        String userOldFirstname = user.getFirstname();
        if(userOldFirstname == null ? newFristName == null : userOldFirstname.equals(newFristName)) throw new NotUpdatedExpetion("New User firstname is not allowed to be the same as the old firstname");

        //change the User firstname and then save and return the new User: 
        user.setFirstname(newFristName);
        userRepository.save(user);

        //message 4 asy communication
        PayloadInformationEvent payload = new PayloadInformationEvent();
        payload.setId(user.getId());
        payload.setNewFields(Map.of("firstname", user.getFirstname()));  
        eventPublisher.publish(user.getId(), EventType.USER_UPDATED, payload);


        LOGGER.info("Successfully updated firstname for user ID {}", id);
        return createUserDTO(user);  //returns the new User 
        }

    /**
     * find a certain user and change the lastname by changeing the name via a update querry ////
     * für einzelnde Fedler macht es sinn einfach das eben via eines updates zu machen und nicht das aus der db alles zu holen, siehe weitere gedanken dazu bei Notizen.txt
     * @param id the user with the id that gets a new name
     * @param newFristName the new firstname
     * @return the User with the updated name by reqeusting the updated user from the db
     * @throws Exception for unecceptet db errors, so for general errors ex. DataAccessException, ConstraintViolationException, JpaSystemException, IllegalArgumentException ....
     * @throws NotUpdatedExpetion when the db did not updatet the users lastname
     */
    public UserDTO updateLastNameById (int id, String newLastName) throws NotUpdatedExpetion {
        LOGGER.trace("Attempting to update lastname for user ID {} to {}", id, newLastName);

        User user = userRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("User was not found in the DB with ID: " + id));
    
        if (user.getLastname().equals(newLastName))
            throw new NotUpdatedExpetion("New lastname is not allowed to be the same as the old lastname");
    
        user.setLastname(newLastName);
        userRepository.save(user);

        //message 4 asy communication
        PayloadInformationEvent payload = new PayloadInformationEvent();
        payload.setId(user.getId());
        payload.setNewFields(Map.of("lastname", user.getLastname()));  
        eventPublisher.publish(user.getId(), EventType.USER_UPDATED, payload);

        LOGGER.info("Successfully updated lastname for user ID {}", id);
        return createUserDTO(user);
    }

    /**
     * find a certain user and change the age by changeing the age via a update querry ////
     * für einzelnde Fedler macht es sinn einfach das eben via eines updates zu machen und nicht das aus der db alles zu holen, siehe weitere gedanken dazu bei Notizen.txt
     * @param id the user with the id that gets a new name
     * @param age the new age of the user
     * @return the User with the updated age by reqeusting the updated user from the db
     * @throws Exception for unecceptet db errors, so for general errors ex. DataAccessException, ConstraintViolationException, JpaSystemException, IllegalArgumentException ....
     * @throws NotUpdatedExpetion when the db did not updatet the users age
     */
    public UserDTO updateAgeById (int id, int newAge) throws NotUpdatedExpetion {
        LOGGER.trace("Attempting to update age for user ID {} to {}", id, newAge);
        if (!isValidAge(newAge)) throw  new IllegalArgumentException("Age is not vaild"); 

        User user = userRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("User was not found in the DB with ID: " + id));
    
        if (user.getAge() == newAge)
            throw new NotUpdatedExpetion("New age is not allowed to be the same as the old age");
    
        user.setAge(newAge);
        userRepository.save(user);

        //message 4 asy communication
        PayloadInformationEvent payload = new PayloadInformationEvent();
        payload.setId(user.getId());
        payload.setNewFields(Map.of("age", user.getAge()));  
        eventPublisher.publish(user.getId(), EventType.USER_UPDATED, payload);

        LOGGER.info("Successfully updated age for user ID {}", id);
        return createUserDTO(user);
    }

    /**
     * find a certain user and change the birthday by changeing the birthday via a update querry ////
     * für einzelnde Fedler macht es sinn einfach das eben via eines updates zu machen und nicht das aus der db alles zu holen, siehe weitere gedanken dazu bei Notizen.txt
     * @param id the user with the id that gets a new name
     * @param newBrithday the new brithday of the user
     * @return the User with the updated brithday by reqeusting the updated user from the db
     * @throws Exception for unecceptet db errors, so for general errors ex. DataAccessException, ConstraintViolationException, JpaSystemException, IllegalArgumentException ....
     * @throws NotUpdatedExpetion when the db did not updatet the users birthday
     */
    public UserDTO updateBirthdayById (int id, String newBirthday) throws NotUpdatedExpetion {
        LOGGER.trace("Attempting to update birthday for user ID {} to {}", id, newBirthday);
        if (!isValidBirthday(newBirthday)) throw  new IllegalArgumentException("Birthday is not vaild"); 

    User user = userRepository.findById(id)
        .orElseThrow(() -> new NotFoundException("User was not found in the DB with ID: " + id));

    if (newBirthday.equals(user.getBirthday())) throw new NotUpdatedExpetion("New birthday is not allowed to be the same as the old birthday");

        user.setBirthday(newBirthday);
        userRepository.save(user);

         //message 4 asy communication
        PayloadInformationEvent payload = new PayloadInformationEvent();
        payload.setId(user.getId());
        payload.setNewFields(Map.of("birthday", user.getBirthday()));  
        eventPublisher.publish(user.getId(), EventType.USER_UPDATED, payload);

        LOGGER.info("Successfully updated birthday for user ID {}", id);
        return createUserDTO(user);
    }

    /**
     * find a certain user and change the number by changeing the number via a update querry ////
     * für einzelnde Fedler macht es sinn einfach das eben via eines updates zu machen und nicht das aus der db alles zu holen, siehe weitere gedanken dazu bei Notizen.txt
     * @param id the user with the id that gets a new name
     * @param newNumber the new Numbe of the user
     * @return the User with the updated age by reqeusting the updated user
     * @throws Exception for unecceptet db errors, so for general errors ex. DataAccessException, ConstraintViolationException, JpaSystemException, IllegalArgumentException ....
     * @throws NotUpdatedExpetion when the db did not updatet the users number
     */
    public UserDTO updateNumberById (int id, String NewNumber) throws NotUpdatedExpetion {
        LOGGER.trace("Attempting to update number for user ID {} to {}", id, NewNumber);
        if (!isValidNumber(NewNumber)) throw  new IllegalArgumentException("Number is not vaild"); 

        User user = userRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("User was not found in the DB with ID: " + id));
    
        if (NewNumber.equals(user.getNumber())) throw new NotUpdatedExpetion("New number is not allowed to be the same as the old number");
    
        user.setNumber(NewNumber);
        userRepository.save(user);
        LOGGER.info("Successfully updated number for user ID {}", id);
        return createUserDTO(user);
    }

    /**
     * find a certain user and change the Email by changeing the Email via a update querry ////
     * für einzelnde Fedler macht es sinn einfach das eben via eines updates zu machen und nicht das aus der db alles zu holen, siehe weitere gedanken dazu bei Notizen.txt
     * @param id the user with the id that gets a new name
     * @param newEmail the new brithday of the user
     * @return the User with the updated age by reqeusting the updated user
     * @throws Exception for unecceptet db errors, so for general errors ex. DataAccessException, ConstraintViolationException, JpaSystemException, IllegalArgumentException ....
     * @throws NotUpdatedExpetion when the db did not updatet the users email
     */
    public UserDTO updateEmailById (int id, String newEmail) throws NotUpdatedExpetion {
        LOGGER.trace("Attempting to update email for user ID {} to {}", id, newEmail);
        if (!isValidEmail(newEmail)) throw  new IllegalArgumentException("Email is not vaild"); 

        if(userRepository.existsByEmail(newEmail)) throw new IllegalArgumentException("Email is not alivalble");

        User user = userRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("User was not found in the DB with ID: " + id));
    
        if (newEmail.equals(user.getEmail()))
            throw new NotUpdatedExpetion("New email is not allowed to be the same as the old email");
    
        user.setEmail(newEmail);
        userRepository.save(user);
        LOGGER.info("Successfully updated email for user ID {}", id);
        return createUserDTO(user);
    }

    /**
     * find a certain user and change the Notes by changeing the Notes via a update querry ////
     * für einzelnde Fedler macht es sinn einfach das eben via eines updates zu machen und nicht das aus der db alles zu holen, siehe weitere gedanken dazu bei Notizen.txt
     * @param id the user with the id that gets a new name
     * @param newEmail the new Notes of the user
     * @return the User with the updated age by reqeusting the updated user
     * @throws Exception for unecceptet db errors, so for general errors ex. DataAccessException, ConstraintViolationException, JpaSystemException, IllegalArgumentException ....
     * @throws NotUpdatedExpetion when the db did not updatet the users notes
     */
    public UserDTO updateNotesById(Integer id, String newNotes) throws NotFoundException, NotUpdatedExpetion {
        LOGGER.trace("Attempting to update notes for user ID {} to {}", id, newNotes);

        User user = userRepository.findById(id)
        .orElseThrow(() -> new NotFoundException("User was not found in the DB with ID: " + id));

        if (newNotes.equals(user.getNotes())) throw new NotUpdatedExpetion("New notes are not allowed to be the same as the old notes");

        user.setNotes(newNotes);
        userRepository.save(user);
        LOGGER.info("Successfully updated notes for user ID {}", id);
        return createUserDTO(user);
    }

   /**
    * Maps a User entity to a UserDTO.
    *
    * @param userEnitiy the User entity to map
    * @return the mapped UserDTO
    */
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
           .setNotes(userEnitiy.getNotes()); 
   }

   /**
    * Validates the format of an email address.
    *
    * @param email the email address to validate
    * @return true if the email is valid, false otherwise
    */
   private boolean isValidEmail(String email) {
       // Regex erlaubt Umlaute im lokalen Teil
       String emailRegex = "^[\\wäöüÄÖÜß.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$";
       return email.matches(emailRegex);
   }

   /**
    * Validates the format of a phone number.
    *
    * @param number the phone number to validate
    * @return true if the number is valid, false otherwise
    */
   private boolean isValidNumber(String number) {
       String phoneRegex = "^(\\+)?[0-9]{8,15}$";
       return number != null && number.matches(phoneRegex);
   }

   /**
    * Validates the format of a birthday string (dd.MM.yyyy).
    *
    * @param birthday the birthday string to validate
    * @return true if the birthday is valid, false otherwise
    */
   private boolean isValidBirthday(String birthday) {
       String birthdayRegex = "^(0[1-9]|[12][0-9]|3[01])\\.(0[1-9]|1[0-2])\\.\\d{4}$";
       if (!birthday.matches(birthdayRegex)) return false;
       DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
       try {
           LocalDate.parse(birthday, formatter);
           return true;
       } catch (DateTimeParseException ex) {
           return false;
       }
   }

   /**
    * Validates the age value.
    *
    * @param age the age to validate
    * @return true if the age is between 0 and 119, false otherwise
    */
   private boolean isValidAge(int age) {
       return age >= 0 && age < 120;
   }
}
