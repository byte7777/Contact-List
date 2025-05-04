
package de.fhms.sweng.contactlist.Inbound.controller.UserController;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import de.fhms.sweng.contactlist.Inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.Services.UserServices.UserGetService;

@RestController
@RequestMapping("/rest/user")
public class FindUserController {

    private UserGetService userGetService;

    @GetMapping("/{id}")
    public UserDTO findUser(@PathVariable Integer id) {
        return userGetService.getOneUserById(id);
    }

    @GetMapping("/{email}")
    public UserDTO findUserByEmail(@PathVariable String email) {
        return userGetService.getOneUserByEmail(email);
    }

     @GetMapping("/getUser/{id}")
    public UserDTO getOneUser(@PathVariable Integer id) {
        return userGetService.getOneUserById(id);
    }

    @GetMapping("/getUserFirstName/{id}")
    public UserDTO getUserFirstName(@PathVariable Integer id) {
        return this.userGetService.getFirstNameById(id);
    }

    @GetMapping("/getUserLastName/{id}")
    public UserDTO getUserLastName(@PathVariable Integer id) {
        return this.userGetService.getLastNameById(id);
    }

    @GetMapping("/getUserFullName/{id}")
    public UserDTO getUserFullName(@PathVariable Integer id) {
        return this.userGetService.getFullnameById(id);
    }

    @GetMapping("/getUserAge/{id}")
    public UserDTO getUserAge(@PathVariable Integer id) {
        return this.userGetService.getAgeById(id);
    }

    @GetMapping("/getUserBirthday/{id}")
    public UserDTO getUserBirthday(@PathVariable Integer id) {
        return this.userGetService.getBrithdayById(id);
    }

    @GetMapping("/getUserEmail/{id}")
    public UserDTO getUserEmail(@PathVariable Integer id) {
        return this.userGetService.getEmailById(id);
    }

    @GetMapping("/getUserNumber/{id}")
    public UserDTO getUserNumber(@PathVariable Integer id) {
        return this.userGetService.getNumberById(id);
    }

    @GetMapping("/getUserNotes/{id}")
    public UserDTO getUserNotes(@PathVariable Integer id) {
        return this.userGetService.getNotesById(id);
    }
}
