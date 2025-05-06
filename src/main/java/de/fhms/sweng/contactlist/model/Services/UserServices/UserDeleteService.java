package de.fhms.sweng.contactlist.model.Services.UserServices;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import de.fhms.sweng.contactlist.model.Exception.NotFoundException;
import de.fhms.sweng.contactlist.outbound.UserRepository;

@Service
public class UserDeleteService {

    private final Logger LOGGER = LoggerFactory.getLogger(getClass());
    
    @Autowired
    private UserRepository userRepository;

    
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
        if (!userRepository.existsById(id)) throw new NotFoundException("User was not found inside the DB");
        LOGGER.info("Attempting to delete user with ID {}", id);
        //delete User
        userRepository.deleteById(id);
        LOGGER.info("Successfully deleted user with ID {}", id);
    }


    public void deleteUserByEmail(String email) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteUserByEmail'");
    }
}
