package de.fhms.sweng.contactlist.Services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import de.fhms.sweng.contactlist.Exception.*;
import de.fhms.sweng.contactlist.model.FriendList;
import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.outbound.UserRepository;
import de.fhms.sweng.contactlist.Exception.*;

@Service
public class UserService {
    
    @Autowired
    private UserRepository userRepository;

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

    public User getUserByFirstName(User user) throws NotFoundException {
        if (user == null)  throw new NotFoundException("User not Found"); 
        return userRepository.findByfirstname(user.getFirstname());
    }

    public User getUserByLastName(User user) throws NotFoundException {
        if (user == null)  throw new NotFoundException("User not Found"); 
        return userRepository.findByfirstname(user.getLastname());
    }

    public User getUserByAge(User user) throws NotFoundException {
        if (user == null)  throw new NotFoundException("User not Found"); 
        return userRepository.findByage(user.getAge());
    }

    public User getUserByBirthday(User user) throws NotFoundException {
        if (user == null) throw new NotFoundException("User not Found");
        return userRepository.findBybirthday(user.getBirthday());
    }
    
    public User getUserByEmail(User user) throws NotFoundException {
        if (user == null) throw new NotFoundException("User not Found");
        return userRepository.findByemail(user.getEmail());
    }




    //test ding 
    public void testUser () {
        User user = new User("Ilyas", "Charrar", 36)
                        .setEmail("ilyas.charrar@test.com");
        user.setEmail("null");
    }

}
