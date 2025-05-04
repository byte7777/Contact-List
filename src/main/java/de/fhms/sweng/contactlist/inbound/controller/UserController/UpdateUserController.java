package de.fhms.sweng.contactlist.Inbound.controller.UserController;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import de.fhms.sweng.contactlist.Inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.Services.UserServices.UserUpdateService;

@RestController
@RequestMapping("/rest/user")
public class UpdateUserController {

    private UserUpdateService userService;
     
    @PutMapping("update/firstname/{id}/{newFirstName}")
    public UserDTO updateUserFirstName(@PathVariable Integer id, @PathVariable String newFirstName) {
        UserDTO user = this.userService.updateFirstNameById(0, newFirstName);
        return user;
    }

    @PutMapping("update/lastname/{id}/{newLastName}")
    public UserDTO updateUserLastName(@PathVariable Integer id, @PathVariable String newLastName) {
        UserDTO user = this.userService.updateLastNameById(0, newLastName);
        return user;
    }

    @PutMapping("update/lastname/{id}/{newFirstName}/{newLastName}")
    public UserDTO updateUserFullName(@PathVariable Integer id, @PathVariable String newFirstName, @PathVariable String newLastName) {
        UserDTO user = this.userService.updateFullNameById(0, newFirstName, newLastName);
        return user;
    }

    @PutMapping("update/lastname/{id}/{FullName}")
    public UserDTO updateUserAge(@PathVariable Integer id, @PathVariable Integer newAge) {
        UserDTO user = this.userService.updateAgeById(0, newAge);
        return user;
    }

    @PutMapping("update/birthday/{id}/{newBirthday}")
    public UserDTO updateUserBirthday(@PathVariable Integer id, @PathVariable String newBirthday) {
        UserDTO user = this.userService.updateBirthdayById(id, newBirthday);
        return user;
    }

    @PutMapping("update/number/{id}/{newNumber}")
    public UserDTO updateUserNumber(@PathVariable Integer id, @PathVariable String newNumber) {
        UserDTO user = this.userService.updateNumberById(id, newNumber);
        return user;
    }

    @PutMapping("update/email/{id}/{newEmail}")
    public UserDTO updateUserEmail(@PathVariable Integer id, @PathVariable String newEmail) {
        UserDTO user = this.userService.updateEmailById(id, newEmail);
        return user;
    }

    @PutMapping("update/notes/{id}/{newNotes}")
    public UserDTO updateUserNotes(@PathVariable Integer id, @PathVariable String newNotes) {
        UserDTO user = this.userService.updateNotesById(id, newNotes);
        return user;
    }
}
