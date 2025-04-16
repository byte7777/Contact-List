package de.fhms.sweng.contactlist.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import de.fhms.sweng.contactlist.Exception.NotFoundExpetion;
import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.outbound.UserRepository;

@Service
public class UserService {
    
    @Autowired
    private UserRepository userRepository;

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User getUserByFirstName(User user) throws NotFoundExpetion {
        if (user == null)  throw new NotFoundExpetion("User not Found"); 
        return userRepository.findByfirstname(user.getFirstname());
    }

    public void saveUser(User user) throws NotFoundExpetion{
        if (user == null)  throw new NotFoundExpetion("User not Found"); 
        userRepository.save(user);
    }

    public void testUser () {
        User user = new User("Ilyas", "Charrar", 36)
                        .setEmail("ilyas.charrar@test.com");
        user.setEmail("null");
    }
}
