
package de.fhms.sweng.contactlist.model.Services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;

import de.fhms.sweng.contactlist.inbound.dto.UserRegisterDto;
import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.model.ExceptionModel.NotFoundException;
import de.fhms.sweng.contactlist.model.ExceptionModel.UserAlreadyExisits;
import de.fhms.sweng.contactlist.outbound.UserRepository;
import io.micrometer.common.lang.NonNull;

public class UserRegisterService {

    private final Logger LOGGER = LoggerFactory.getLogger(getClass());

    
    @Autowired
    private UserRepository userRepository;

      /**
     * Creates a new User. If the user is already in the db it throws a new UserAleradyExitits expetion and does NOT UPDATE the User!!
     * For Update please use the spefic Update method 
     * @param user
     * @throws NotFoundException
     * @throws UserAlreadyExisits
     */ 
    //TODO ADD JWT 
    public void registerUser(UserRegisterDto user) throws NotFoundException, UserAlreadyExisits{
        //if given User is null
        if (user == null)  {
            LOGGER.error("The given User is null");
            throw new NotFoundException("User not found inside the db"); 
        }

        if (isEmailExisting(user.getEmail())) throw new UserAlreadyExisits("User already exists"); //problem maybe ? => was ist wenn alles gleich ist, woran macht man dann unterschied?
        
        //save User
        var userEntity = createUser(user);
        userRepository.save(userEntity);
        LOGGER.info("User with ID {} has been saved successfully", userEntity.getId());
    }

    private boolean isEmailExisting(String email) {
       return userRepository.findByemail(email) != null;
    }

    private User createUser(UserRegisterDto user) {
        return new User()
        .setEmail(user.getEmail()); // TODO: ADD ATTIBUTES
    }
}