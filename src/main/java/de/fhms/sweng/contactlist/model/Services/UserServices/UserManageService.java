package de.fhms.sweng.contactlist.model.Services.UserServices;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.model.Exception.NotFoundException;
import de.fhms.sweng.contactlist.model.Exception.UserAlreadyExisits;
import de.fhms.sweng.contactlist.outbound.UserRepository;

public class UserManageService {
    
    private final Logger LOGGER = LoggerFactory.getLogger(getClass());

    
    @Autowired
    private UserRepository userRepository;

      /**
     * Creates a new User. If the user is already in the db it throws a new UserAleradyExitits expetion and does NOT UPDATE the User!!
     * For Update please use the spefic Update method 
     * @param user the new User
     * @throws NotFoundException
     * @throws UserAlreadyExisits
     */ 
    //TODO ADD JWT 
    public void registerUser(UserDTO user) throws NotFoundException, UserAlreadyExisits{
        if (user == null)  {
            LOGGER.error("The given User is null");
            throw new NotFoundException("User not found inside the db"); 
        }

        if (isEmailExisting(user.getEmail())) throw new UserAlreadyExisits("User already exists"); 
        //save User
        User userEntity = createUser(user);
        userRepository.save(userEntity);
        LOGGER.info("User with ID {} has been saved successfully", userEntity.getId());
    }

      public User loginUser(User user) throws NotFoundException, UserAlreadyExisits{
        //TODO
        return null;
    }

    public User changePw(User user) {
        //TODO
        return null; 
    }

    private boolean isEmailExisting(String email) {
        return userRepository.findByemail(email) != null;
     }
 
     //mapping from DTO TO USER for DB 
     private User createUser(UserDTO userDTO) {
         return new User()
         .setFirstname(userDTO.getFirstname())
         .setLastname(userDTO.getLastname())
         .setPassword(userDTO.getPassword()) 
         .setEmail(userDTO.getEmail()); 
     }
}
