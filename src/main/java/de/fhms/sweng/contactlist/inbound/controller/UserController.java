package de.fhms.sweng.contactlist.inbound.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.model.Services.UserService;

//Post für neue ressorce
//put um neue ressource updaten 

@RestController
@RequestMapping("/rest/user")
public class UserController {
    
    private UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }


    @PostMapping("/getOneUser/{id}")
    public UserDTO getOneUser(@PathVariable Integer id) {
        User user = this.userService.getOneUserById(id);
        return UserMapper.toDto(user);
    }

    //TODO userMapper noch hinzufügen
    @PostMapping("registerUser/{id}")
    public void registerUser(@RequestBody UserDTO newUser) {
        this.userService.registerUser(userMapper.toEntity(newUser));
    }

    //TODO FUNKT NOCH NICHT, WEIL DIE INTERNE METHODE NOCH VERVOLLSTÄNDIG WERDEN MUSS 
    @PostMapping("loginUser/{id}")
    public UserDTO loginUser(@RequestBody UserDTO newUser) {
        User user = this.userService.loginUser(userMapper.toEntity(newUser));
        return UserMapper.toDto(user);
    }

    //TODO MACHT FAXXEN WEIL IRGENDWIE MIT TRY CATCH KP BRO?
    @DeleteMapping("deleteUser/{id}")
    public void deleteUser(@PathVariable Integer id) {
        this.userService.deleteUserById(id);
    }
    
    
    //GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS
    //GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS
     //GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS
      //GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS
       //GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS
        //GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS
         //GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS


    @GetMapping("getUserFirstName/{id}")
    public String getUserFirstName(@PathVariable Integer id) {
        String userFirsName = this.userService.getFirstNameById(id);
        return userFirsName;
    }

    @GetMapping("getUserLastName/{id}")
    public String getUserLastName(@PathVariable Integer id) {
        String userLastName = this.userService.getLastNameById(id);
        return userLastName;
    }

    @GetMapping("getUserFullName/{id}")
    public String getUserFullName(@PathVariable Integer id) {
        String userFullName = this.userService.getFullnameById(id);
        return userFullName;
    }

    @GetMapping("getUserAge/{id}")
    public int getUserAge(@PathVariable Integer id) {
        int userAge = this.userService.getAgeById(id);
        return userAge;
    }

    @GetMapping("getUserBirthday/{id}")
    public String getUserBirthday(@PathVariable Integer id) {
        String userBirthday = this.userService.getBrithdayById(id);
        return userBirthday;
    }

    @GetMapping("getUserEmail/{id}")
    public String getUserEmail(@PathVariable Integer id) {
        String userEmail = this.userService.getEmailById(id);
        return userEmail;
    }

    @GetMapping("getUserNumber/{id}")
    public String getUserNumber(@PathVariable Integer id) {
        String userNumber = this.userService.getNumberById(id);
        return userNumber;
    }

    @GetMapping("getUserNotes/{id}")
    public String getUserNotes(@PathVariable Integer id) {
        String userNotes = this.userService.getNotesById(id);
        return userNotes;
    }

    //POST

}
