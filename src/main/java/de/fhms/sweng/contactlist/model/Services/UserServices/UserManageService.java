package de.fhms.sweng.contactlist.model.Services.UserServices;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.Address;
import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.model.Exception.NotFoundException;
import de.fhms.sweng.contactlist.model.Exception.AlreadyExisits;
import de.fhms.sweng.contactlist.outbound.UserRepository;

@Service
public class UserManageService {
    
    private final Logger LOGGER = LoggerFactory.getLogger(getClass());

    
    @Autowired
    private UserRepository userRepository;

      /**
     * Creates a new User. If the user is already in the db it throws a new UserAleradyExitits expetion and does NOT UPDATE the User!!
     * For Update please use the spefic Update method 
     * @param user the new User
     * @throws NotFoundException
     * @throws AlreadyExisits
     */ 
    //TODO ADD JWT 
    public void registerUser(UserDTO userDTO) throws NotFoundException, AlreadyExisits{
        if (userDTO == null)  {
            LOGGER.error("The given User is null");
            throw new IllegalArgumentException("User was null"); 
        }

        if (isEmailExisting(userDTO.getEmail())) throw new AlreadyExisits("User already exists"); 

        //save User
        User userEntity = createNewUser(userDTO);

        //add FriendList and Address but thier are empty

        userRepository.save(userEntity);
        LOGGER.info("User with ID {} has been saved successfully", userEntity.getId());
    }

      public User loginUser(User user) throws NotFoundException, AlreadyExisits{
        //TODO
        return null;
    }

    public User changePw(User user) {
        //TODO
        return null; 
    }

    private boolean isEmailExisting(String email) {
        return userRepository.findByEmail(email) != null;
     }
 
     //mapping from DTO TO USER for DB 
     private User createNewUser(UserDTO userDTO) {

        //THE IDEA: The User can have a address but it is not ness. for the regestration. 
        //When the user has a address, then it can be automaticly be updated, but if not the address can be updated later
       
        //add Information: 
        Address address;
        if (userDTO.getAddressDTO() != null) {
             address = new Address()
                .setStreet(userDTO.getAddressDTO().getStreet())
                .setCity(userDTO.getAddressDTO().getCity())
                .setZipCode(userDTO.getAddressDTO().getZipCode())
                .setState(userDTO.getAddressDTO().getState())
                .setCountry(userDTO.getAddressDTO().getCountry());
        } else {
            address = new Address(); 
        }
    
        //Return a new User with only the need attribute. The Construcot of User already builds a FriendList
         return new User()
         .setFirstname(userDTO.getFirstname())
         .setLastname(userDTO.getLastname())
         .setPassword(userDTO.getPassword()) 
         .setEmail(userDTO.getEmail())
         .setAddress(address);
     }
}
