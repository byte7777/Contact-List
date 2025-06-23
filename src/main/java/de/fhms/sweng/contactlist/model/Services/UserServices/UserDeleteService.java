package de.fhms.sweng.contactlist.model.Services.UserServices;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import de.fhms.sweng.contactlist.model.EventPublisher.EventType;
import de.fhms.sweng.contactlist.model.EventPublisher.Outbox.OutboxEventService;
import de.fhms.sweng.contactlist.model.EventPublisher.PayloadInformationEvent;
import de.fhms.sweng.contactlist.model.Exception.NotFoundException;
import de.fhms.sweng.contactlist.model.FriendList;
import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.outbound.FriendListRepository;
import de.fhms.sweng.contactlist.outbound.UserRepository;
import jakarta.transaction.Transactional;

/**
 * Service for deleting users from the system.
 * Handles removal of user records, updates friend lists, and publishes user deletion events.
 * Provides methods to delete users by ID or email, ensuring consistency across related entities.
 */
@Service
@Transactional
public class UserDeleteService {

    private final Logger LOGGER = LoggerFactory.getLogger(getClass());
    
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private OutboxEventService eventPublisher;
    @Autowired
    private FriendListRepository friendListRepo;
    
    /**
     * Deletes a User. If the user is was not found in the db then it throws a new NotFoundExpetion. If the User Exisits it will be deleted.
     *
     * @param user that should be deleted
     * @throws NotFoundException when the user is not found in the db
     * @throws Exception for unecceptet db errors, so for general errors ex. DataAccessException, ConstraintViolationException, JpaSystemException, IllegalArgumentException ...
     */ 
    public void deleteUserById(int id) throws NotFoundException {
        LOGGER.trace("Started deleteUserById for user ID {}", id);

        //check if user exists in the db 
        if (!userRepository.existsById(id)) throw new NotFoundException("User was not found inside the DB");
        LOGGER.info("Attempting to delete user with ID {}", id);

        //delete User
        userRepository.deleteById(id);
        LOGGER.info("Successfully deleted user with ID {}", id);

        //delete user from every friendlist he is inside
        List<FriendList> allFriendLists = friendListRepo.findAll();
        for (FriendList fl : allFriendLists) {
            fl.getFriendList().removeIf(friend -> friend.getId() == id);
            friendListRepo.save(fl);
        }

        //delete User asymessage
        PayloadInformationEvent payload = null;
        eventPublisher.publish(id, EventType.USER_DELETED, payload);
    }

    /**
     * Deletes a User via the email. If the user is was not found in the db then it throws a new NotFoundExpetion. If the User Exisits it will be deleted.
     *
     * @param user that should be deleted
     * @throws NotFoundException when the user is not found in the db
     * @throws Exception for unecceptet db errors, so for general errors ex. DataAccessException, ConstraintViolationException, JpaSystemException, IllegalArgumentException ...
     */ 
    public void deleteUserByEmail(String email) {
        LOGGER.trace("Started deleteUserByEmail for user email {}", email);
        if (email == null ) throw new IllegalArgumentException("email can not be empty");
        User user = userRepository.findByEmail(email);

        if(!userRepository.existsByEmail(email)) throw new NotFoundException("User was not found inside the DB");

        userRepository.deleteByEmail(email);
        LOGGER.info("Successfully deleted user with ID {}", email);

        //delete user from every friendlist he is inside
        List<FriendList> allFriendLists = friendListRepo.findAll();
        for (FriendList fl : allFriendLists) {
            fl.getFriendList().removeIf(friend -> friend.getEmail().equals(email));
            friendListRepo.save(fl);
        }

        //delete User asymessage
        PayloadInformationEvent payload = null; //empty because is user is deleted
        eventPublisher.publish(user.getId(), EventType.USER_DELETED, payload);
    }

}
