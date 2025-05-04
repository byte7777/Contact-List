package de.fhms.sweng.contactlist.inbound.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.inbound.mapping.userMapper;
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

    @PostMapping("registerUser/{id}")
    public void registerUser(@RequestBody UserDTO newUser) {
        this.userService.registerUser(userMapper.toEntity(newUser));
    }

    @PostMapping("loginUser/{id}")
    public UserDTO loginUser(@RequestBody UserDTO newUser) {
        User user = this.userService.loginUser(userMapper.toEntity(newUser));
        return userMapper.toDTO(user);
    }

    @DeleteMapping("deleteUser/{id}")
    public void deleteUser(@PathVariable Integer id) {
try {         this.userService.deleteUserById(id);
    
        } catch (NotFoundException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage(), e);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Unbekannter Fehler", e);
        } 
    }
    
    
    
    //GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS
    //GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS
     //GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS
      //GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS
       //GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS
        //GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS
         //GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS

    @GetMapping("/getUser/{id}/{firstname}/{lastname}")
    public UserDTO getOneUser(@PathVariable Integer id, @PathVariable String firstname, String lastname) {
        this.userService.
        User user = this.userService.getOneUserById(id);
        return userMapper.toDTO(user);
    }

    @GetMapping("getUserFirstName/{id}")
    public String getUserFirstName(@PathVariable Integer id) {
        return this.userService.getFirstNameById(id);
    }

    @GetMapping("getUserLastName/{id}")
    public String getUserLastName(@PathVariable Integer id) {
        return this.userService.getLastNameById(id);
    }

    @GetMapping("getUserFullName/{id}")
    public String getUserFullName(@PathVariable Integer id) {
        return this.userService.getFullnameById(id);
    }

    @GetMapping("getUserAge/{id}")
    public int getUserAge(@PathVariable Integer id) {
        return this.userService.getAgeById(id);
    }

    @GetMapping("getUserBirthday/{id}")
    public String getUserBirthday(@PathVariable Integer id) {
        return this.userService.getBrithdayById(id);
    }

    @GetMapping("getUserEmail/{id}")
    public String getUserEmail(@PathVariable Integer id) {
        return this.userService.getEmailById(id);
    }

    @GetMapping("getUserNumber/{id}")
    public String getUserNumber(@PathVariable Integer id) {
        return this.userService.getNumberById(id);
    }

    @GetMapping("getUserNotes/{id}")
    public String getUserNotes(@PathVariable Integer id) {
        return this.userService.getNotesById(id);
    }

    @PutMapping("/user/{id}")
    public void updateUser(@PathVariable int id, @RequestBody UserDTO dto) {
        userService.updateUser(id, userMapper.toEntity(dto));
    }

    @PutMapping("update/firstname/{id}/{newFirstName}")
    public UserDTO updateUserFirstName(@PathVariable Integer id, @PathVariable String newFirstName) {
        User user = this.userService.updateFirstNameById(0, newFirstName);
        return userMapper.toDTO(user);
    }

    @PutMapping("update/lastname/{id}/{newLastName}")
    public UserDTO updateUserLastName(@PathVariable Integer id, @PathVariable String newLastName) {
        User user = this.userService.updateLastNameById(0, newLastName);
        return userMapper.toDTO(user);
    }

    @PutMapping("update/lastname/{id}/{newFirstName}/{newLastName}")
    public UserDTO updateUserFullName(@PathVariable Integer id, @PathVariable String newFirstName, @PathVariable String newLastName) {
        User user = this.userService.updateFullNameById(0, newFirstName, newLastName);
        return userMapper.toDTO(user);
    }

    @PutMapping("update/lastname/{id}/{FullName}")
    public UserDTO updateUserAge(@PathVariable Integer id, @PathVariable Integer newAge) {
        User user = this.userService.updateAgeById(0, newAge);
        return userMapper.toDTO(user);
    }

    @PutMapping("update/birthday/{id}/{newBirthday}")
    public UserDTO updateUserBirthday(@PathVariable Integer id, @PathVariable String newBirthday) {
        User user = this.userService.updateBirthdayById(id, newBirthday);
        return userMapper.toDTO(user);
    }

    @PutMapping("update/number/{id}/{newNumber}")
    public UserDTO updateUserNumber(@PathVariable Integer id, @PathVariable String newNumber) {
        User user = this.userService.updateNumberById(id, newNumber);
        return userMapper.toDTO(user);
    }

    @PutMapping("update/email/{id}/{newEmail}")
    public UserDTO updateUserEmail(@PathVariable Integer id, @PathVariable String newEmail) {
        User user = this.userService.updateEmailById(id, newEmail);
        return userMapper.toDTO(user);
    }

    @PutMapping("update/notes/{id}/{newNotes}")
    public UserDTO updateUserNotes(@PathVariable Integer id, @PathVariable String newNotes) {
        User user = this.userService.updateNotesById(id, newNotes);
        return userMapper.toDTO(user);
    }
}