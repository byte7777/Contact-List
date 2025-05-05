
package de.fhms.sweng.contactlist.inbound.controller.UserController;


import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.Services.UserServices.UserGetService;

@RestController
@RequestMapping("/rest/user")
public class SearchUserController {

    private UserGetService userGetService;

    //single User 

    @GetMapping("/{id}")
    public UserDTO findUser(@PathVariable Integer id) {
        return userGetService.getOneUserById(id);
    }

    @GetMapping("/{email}")
    public UserDTO findUsersByEmail(@PathVariable String email) {
        return userGetService.getOneUserByEmail(email);
    }

    //attribute search

    @GetMapping("/all/firstname/{firstname}")
    public List<UserDTO> getAllUsersWithFirstName(@PathVariable String fristname) {
        return this.userGetService.getAllUsersWithFirstName(fristname);
    }

    @GetMapping("/getUserLastName/{id}")
    public List<UserDTO> getAllUsersWithLastName(@PathVariable String lastname) {
        return this.userGetService.getAllUsersWithLastName(lastname);
    }

    @GetMapping("/getUserAge/{id}")
    public List<UserDTO> getAllUsersWithAge(@PathVariable Integer age) {
        return this.userGetService.getAllUsersWithAge(age);
    }

    @GetMapping("/getUserBirthday/{id}")
    public List<UserDTO> getAllUsersWithBirthday(@PathVariable String birthday) {
        return this.userGetService.getAllUsersWithBrithday(birthday);
    }

    @GetMapping("/getUserEmail/{id}")
    public UserDTO getUsersWithEmail(@PathVariable Integer id) {
        return this.userGetService.getEmailById(id);
    }

    @GetMapping("/getUserNumber/{id}")
    public List<UserDTO> getAllUsersWithNumber(@PathVariable String number) {
        return this.userGetService.getAllUsersWithNumber(number);
    }

    //TODO anpassen das so machen das man nur die Notizen sieht die man auch sehen sollte 
    @GetMapping("/getUserNotes/{id}")
    public UserDTO getUsersNotes(@PathVariable Integer id) {
        return this.userGetService.getNotesById(id);
    }
}
