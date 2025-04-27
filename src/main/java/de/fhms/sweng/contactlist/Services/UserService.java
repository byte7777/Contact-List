package de.fhms.sweng.contactlist.Services;

import java.rmi.server.ExportException;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import de.fhms.sweng.contactlist.Exception.*;
import de.fhms.sweng.contactlist.model.FriendList;
import de.fhms.sweng.contactlist.model.Notfications;
import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.outbound.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import de.fhms.sweng.contactlist.Exception.*;

@Service
public class UserService {
    
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserService userService;

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    //TO DO
    //Wirft keine Expection ? also (Example.of(user)) ist scheisse 
    public void saveUser(User user) throws NotFoundException, UserAlreadyExisits{
        //if given User is null
        if (user == null)  throw new NotFoundException("User not Found"); 

        //if User is already existing 
        //example.of(user) => erstellt ein Query by example ---> sucht das Objekt mit allen nicht null feldern als Filter 
        //--> Also wenn man z.B nur den Vorname hat, wird das für die Suche verwendet
        if (userRepository.exists(Example.of(user))) throw new UserAlreadyExisits("User already exists"); //problem maybe ? => was ist wenn alles gleich ist, woran macht man dann unterschied?
        
        //save User
        userRepository.save(user);
    }



    public void deleteUserById(Long id) throws NotFoundException {
        // if givben Id is null
        if (id == null) throw new NotFoundException("ID is null");

        //if given User is not in db 
        if (!userRepository.existsById(id)) throw new NotFoundException("User not Found in DB");

        //delete User
        userRepository.deleteById(id);
    }

   
     
    //Updates the User, if the user does not exisits throws an exception
    public void updateUser(User user) {
        //TODO
    }




    //  basic get methods?

    //return type muss hier noch gefixxt werden aber grade kb darauf 
    //man müsste dafür dann eigene Querrys machen 

    //eig sind das unnötige mehtodne, weil man ja das Objekt sowieso hat und dann eifnach den Getter aufrufen kann???
    //TODO

    /* 
    public String getFristnameByUser(User user) throws NotFoundException {
        if (user == null)  throw new NotFoundException("User is null"); 
        return userRepository.findByfirstname(user.getFirstname());
    }

    public String getLastnameByUser(User user) throws NotFoundException {
        if (user == null)  throw new NotFoundException("User is null"); 
        return userRepository.findByfirstname(user.getLastname());
    }

    public User getFullNameByUser(User user) throws NotFoundException {

    }

    public int getAgeByUser(User user) throws NotFoundException {
        if (user == null)  throw new NotFoundException("User is null"); 
        return userRepository.findByage(user.getAge());
    }

    public String getBrithdayByUser(User user) throws NotFoundException {
        if (user == null) throw new NotFoundException("User is null");
        return userRepository.findBybirthday(user.getBirthday());
    }
    
    public String getEmailByEmail(User user) throws NotFoundException {
        if (user == null) throw new NotFoundException("User is null");
        return userRepository.findByemail(user.getEmail());
    }
    */

   

    //sucht den Firstname via der Id des Users
    public String getFirstNameById(int id) throws NotFoundException, Exception {
        //tryed erstma ob der User gibt und wenn nix gibt wirf error
        try {
        User user = userRepository.findById(id) //man holt sich den User zunächst von Rep, macht als n Db aufruf
        .orElseThrow(() -> new NotFoundException("User not found with id: " + id)); //wirft sofort error wenn die db nichts finded

        //if the first name is null und checkt dann halt (duh?!)
        String fn = user.getFirstname(); 
        if (fn == null) throw new NotFoundException("User firstname is null"); 
        return user.getFirstname(); //retrun dann halt das gewünschte objekt

        //wenn error halt zum Catchen
        } catch (NotFoundException e) { //Wird das überhaupt aufgerufen ??, weil das ja nie geworfen werden kann???
            e.printStackTrace();
            throw new NotFoundException("User does not have a Fristname");
        } catch (Exception e) {
            e.printStackTrace();
            throw new Exception("Unknown Error while fetching firstname of the User");
        }
       
    }

    //sucht den Lastname via der Id des Users
    public String getLastNameById(int id) throws NotFoundException, Exception {
        //tryed erstma ob der User gibt und wenn nix gibt wirf error
        try {
        User user = userRepository.findById(id)
        .orElseThrow(() -> new NotFoundException("User not found with id: " + id)); //wirft sofort error wenn 

        //if the first name is null und checkt dann halt (duh?!)
        String fn = user.getLastname();
        if (fn == null) throw new NotFoundException("User firstname is null");
        return user.getLastname();

        //wenn error halt zum Catchen
        } catch (NotFoundException e) { //Wird das überhaupt aufgerufen ??, weil das ja nie geworfen werden kann???
            e.printStackTrace();
            throw new NotFoundException("User does not have a Fristname");
        } catch (Exception e) {
            e.printStackTrace();
            throw new Exception("Unknown Error while fetching firstname of the User");
        }
       
    }
    
    //einfach als hilfsmethode dass man nicht beides aufrufen muss
    public String getFullnameById(int id) throws NotFoundException, Exception {

        //ruft halt intern die Methoden auf nh 
       try {
        String fm = userService.getFirstNameById(id);
        String ln = userService.getLastNameById(id);
        return fm + ln; 

        // catch teil eig wie oben nh 
       } catch (NotFoundException e) { 
        e.printStackTrace();
        throw new NotFoundException("User does not have a Fristname or lastname");
    } catch (Exception e) {
        e.printStackTrace();
        throw new Exception("Unknown Error while fetching the fullname of the User");
    }

    }
     
    public int getAgeById(int id) throws NotFoundException, Exception {
        //find User via der Id und throwed halt ne Expcetion bei nem Fehler 
        try {
            User user = userRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("User not found with Id: "+ id));

            //get FrindList and validdate
            int age = user.getAge();
           // if (age == -1) mabye sowas hinzufügen ??
            return age;

            //Catch teil 
        } catch (NotFoundException e) { 
            e.printStackTrace();
            throw new NotFoundException("User does not have a Fristname or lastname");
        } catch (Exception e) {
            e.printStackTrace();
            throw new Exception("Unknown Error while fetching the fullname of the User");
        }

    }   

    public String getBrithdayById(int id) throws NotFoundException, Exception {
        //find User via der Id und throwed halt ne Expcetion bei nem Fehler 
        try {
            User user = userRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("User not found with Id: "+ id));

            //hotl sich den GebB
            String bd = user.getBirthday();
            if(bd == null) throw new NotFoundException("Birthday is null");
            return bd;

            //Catch teil 
        } catch (NotFoundException e) { 
            e.printStackTrace();
            throw new NotFoundException("User does not have a Fristname or lastname");
        } catch (Exception e) {
            e.printStackTrace();
            throw new Exception("Unknown Error while fetching the fullname of the User");
        }

    }

    //Sieh Kommentare oben für verstädnis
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
    
    //Sieh Kommentare oben für verstädnis
    public String getEmailById(int id) throws NotFoundException, Exception {
        try {
            User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found with Id: " + id));
    
            String email = user.getEmail();
            if (email == null) throw new NotFoundException("Email is null");
            return email;
    
        } catch (NotFoundException e) { 
            e.printStackTrace();
            throw new NotFoundException("User does not have an email");
        } catch (Exception e) {
            e.printStackTrace();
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

    //update Sachen !!
    //update Sachen !!
    //update Sachen !!
    //update Sachen !!
    //update Sachen !!

  
    /**
     * find a certain user and change the firstname by changeing the name via a update querry ////
     * für einzelnde Fedler macht es sinn einfach das eben via eines updates zu machen und nicht das aus der db alles zu holen, siehe weitere gedanken dazu bei Notizen.txt
     * @param id the user with the id that gets a new name
     * @param newFristName the new firstname
     * @return the User with the updated name
     * @throws Exception for unecceptet db errors, so for general errors ex. DataAccessException, ConstraintViolationException, JpaSystemException, IllegalArgumentException ....
     * @throws NotUpdatedExpetion when the db did not updatet the users firstname
     * 
     */
    public User updateFirstNameById (int id, String newFristName) throws Exception, NotUpdatedExpetion {
        //tryed halt wieder ob er auf db zuugreifen kann und fehler werden halt unten gecatched, überprüft dann ob der das geupdetet hat
        try {
            int changedStatus = userRepository.updateFirstNameById(id, newFristName);
            if (changedStatus == 0) throw new NotUpdatedExpetion("Firstname was not updatet of the User with id: " + id); //wenn das 0 ist, dann hat er nichts geändert
            return userRepository.findByfirstname(newFristName);

     //catch teil eig wie oben einfach        
    } catch (Exception e) {
        e.printStackTrace();
        throw new Exception(e.toString());
        }
    }

     /**
     * find a certain user and change the lastname by changeing the name via a update querry ////
     * für einzelnde Fedler macht es sinn einfach das eben via eines updates zu machen und nicht das aus der db alles zu holen, siehe weitere gedanken dazu bei Notizen.txt
     * @param id the user with the id that gets a new name
     * @param newFristName the new firstname
     * @return the User with the updated name
     * @throws Exception for unecceptet db errors, so for general errors ex. DataAccessException, ConstraintViolationException, JpaSystemException, IllegalArgumentException ....
     * @throws NotUpdatedExpetion when the db did not updatet the users firstname
     * 
     */
    public User updateLastNameById (int id, String newLastName) throws Exception, NotUpdatedExpetion {
        //tryed halt wieder ob er auf db zuugreifen kann und fehler werden halt unten gecatched, überprüft dann ob der das geupdetet hat
        try {
            int changedStatus = userRepository.updateLastNameById(id, newLastName);
            if (changedStatus == 0) throw new NotUpdatedExpetion("Firstname was not updatet of the User with id: " + id); //wenn das 0 ist, dann hat er nichts geändert
            return userRepository.findBylastname(newLastName);

     //catch teil eig wie oben einfach        
    } catch (Exception e) {
        e.printStackTrace();
        throw new Exception(e.toString());
        }
    }

        /**
     * find a certain user and change the firstname by changeing the name via a update querry ////
     * für einzelnde Fedler macht es sinn einfach das eben via eines updates zu machen und nicht das aus der db alles zu holen, siehe weitere gedanken dazu bei Notizen.txt
     * @param id the user with the id that gets a new name
     * @param newFristName the new firstname
     * @return the User with the updated name
     * @throws Exception for unecceptet db errors, so for general errors ex. DataAccessException, ConstraintViolationException, JpaSystemException, IllegalArgumentException ....
     * @throws NotUpdatedExpetion when the db did not updatet the users firstname
     * 
     */
    public User updateFullNameById (int id, String newfirstName, String newLastName) throws Exception, NotUpdatedExpetion {
        //tryed halt wieder ob er auf db zuugreifen kann und fehler werden halt unten gecatched, überprüft dann ob der das geupdetet hat
        try {
            int changedStatus = userRepository.updateLastNameById(id, newLastName);
            if (changedStatus == 0) throw new NotUpdatedExpetion("Firstname was not updatet of the User with id: " + id); //wenn das 0 ist, dann hat er nichts geändert
            return userRepository.findBylastname(newLastName);

     //catch teil eig wie oben einfach        
    } catch (Exception e) {
        e.printStackTrace();
        throw new Exception(e.toString());
        }
    }

    //test ding 
    public void testUser () {
        User user = new User("Ilyas", "Charrar", 36)
                        .setEmail("ilyas.charrar@test.com");
        user.setEmail("null");
    }

}
