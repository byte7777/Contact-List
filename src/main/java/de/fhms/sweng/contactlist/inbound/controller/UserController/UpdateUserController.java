package de.fhms.sweng.contactlist.inbound.controller.UserController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.Services.UserServices.UserUpdateService;

@RestController
@RequestMapping("/rest/users")
public class UpdateUserController {

    @Autowired
    private UserUpdateService userService;
    
    @PreAuthorize("#id == authentication.principal.id" ) //or hasAuthority('ADMIN')")
    @PutMapping("update/firstname/{id}/{newFirstName}")
    public UserDTO updateUserFirstName(@PathVariable Integer id, @PathVariable String newFirstName) {
        UserDTO user = this.userService.updateFirstNameById(0, newFirstName);
        return user;
    }

    @PreAuthorize("#id == authentication.principal.id" ) //or hasAuthority('ADMIN')")
    @PutMapping("update/lastname/{id}/{newLastName}")
    public UserDTO updateUserLastName(@PathVariable Integer id, @PathVariable String newLastName) {
        UserDTO user = this.userService.updateLastNameById(0, newLastName);
        return user;
    }

    /* 
    @PutMapping("update/lastname/{id}/{newFirstName}/{newLastName}")
    public UserDTO updateUserFullName(@PathVariable Integer id, @PathVariable String newFirstName, @PathVariable String newLastName) {
        UserDTO user = this.userService.updateFullNameById(0, newFirstName, newLastName);
        return user;
    }*/
     
    @PreAuthorize("#id == authentication.principal.id" ) //or hasAuthority('ADMIN')")
    @PutMapping("update/lastname/{id}/{FullAge}")
    public UserDTO updateUserAge(@PathVariable Integer id, @PathVariable Integer newAge) {
        UserDTO user = this.userService.updateAgeById(0, newAge);
        return user;
    }

    @PreAuthorize("#id == authentication.principal.id" ) //or hasAuthority('ADMIN')")
    @PutMapping("update/birthday/{id}/{newBirthday}")
    public UserDTO updateUserBirthday(@PathVariable Integer id, @PathVariable String newBirthday) {
        UserDTO user = this.userService.updateBirthdayById(id, newBirthday);
        return user;
    }

    @PreAuthorize("#id == authentication.principal.id" ) //or hasAuthority('ADMIN')")
    @PutMapping("update/number/{id}/{newNumber}")
    public UserDTO updateUserNumber(@PathVariable Integer id, @PathVariable String newNumber) {
        UserDTO user = this.userService.updateNumberById(id, newNumber);
        return user;
    }

    @PreAuthorize("#id == authentication.principal.id" ) //or hasAuthority('ADMIN')")
    @PutMapping("update/email/{id}/{newEmail}")
    public UserDTO updateUserEmail(@PathVariable Integer id, @PathVariable String newEmail) {
        UserDTO user = this.userService.updateEmailById(id, newEmail);
        return user;
    }

    @PreAuthorize("#id == authentication.principal.id" ) //or hasAuthority('ADMIN')")
    @PutMapping("update/notes/{id}/{newNotes}")
    public UserDTO updateUserNotes(@PathVariable Integer id, @PathVariable String newNotes) {
        UserDTO user = this.userService.updateNotesById(id, newNotes);
        return user;
    } 
}
