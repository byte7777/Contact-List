package de.fhms.sweng.contactlist.inbound.controller.UserController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import de.fhms.sweng.contactlist.inbound.Security.JwtValidator;
import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.Services.UserServices.UserUpdateService;

@RestController
@RequestMapping("/rest/users")
public class UpdateUserController {

    @Autowired
    private UserUpdateService userService;
    @Autowired
    private JwtValidator jwtValidator;
    
    @PreAuthorize("isAuthenticated()") //or hasAuthority('ADMIN')")
    @PutMapping("update/firstname/{newFirstName}")
    public UserDTO updateUserFirstName(@RequestHeader String Authorization, @PathVariable String newFirstName) {
        int id = jwtValidator.getUserId(Authorization.substring(7));
        UserDTO user = this.userService.updateFirstNameById(id, newFirstName);
        return user;
    }

    @PreAuthorize("isAuthenticated()" ) //or hasAuthority('ADMIN')")
    @PutMapping("update/lastname/{newLastName}")
    public UserDTO updateUserLastName(@RequestHeader String Authorization, @PathVariable String newLastName) {
        int id = jwtValidator.getUserId(Authorization.substring(7));
        UserDTO user = this.userService.updateLastNameById(id, newLastName);
        return user;
    }

    /* 
    @PutMapping("update/lastname/{id}/{newFirstName}/{newLastName}")
    public UserDTO updateUserFullName(@PathVariable Integer id, @PathVariable String newFirstName, @PathVariable String newLastName) {
        UserDTO user = this.userService.updateFullNameById(0, newFirstName, newLastName);
        return user;
    }*/
     
    @PreAuthorize("isAuthenticated()" ) //or hasAuthority('ADMIN')")
    @PutMapping("update/age/{FullAge}")
    public UserDTO updateUserAge(@RequestHeader String Authorization, @PathVariable Integer newAge) {
        int id = jwtValidator.getUserId(Authorization.substring(7));
        UserDTO user = this.userService.updateAgeById(id , newAge);
        return user;
    }

    @PreAuthorize("isAuthenticated()" ) //or hasAuthority('ADMIN')")
    @PutMapping("update/birthday/{newBirthday}")
    public UserDTO updateUserBirthday(@RequestHeader String Authorization, @PathVariable String newBirthday) {
        int id = jwtValidator.getUserId(Authorization.substring(7));
        UserDTO user = this.userService.updateBirthdayById(id, newBirthday);
        return user;
    }

    @PreAuthorize("isAuthenticated()" ) //or hasAuthority('ADMIN')")
    @PutMapping("update/number/{newNumber}")
    public UserDTO updateUserNumber(@RequestHeader String Authorization, @PathVariable String newNumber) {
        int id = jwtValidator.getUserId(Authorization.substring(7));
        UserDTO user = this.userService.updateNumberById(id, newNumber);
        return user;
    }

    @PreAuthorize("isAuthenticated()" ) //or hasAuthority('ADMIN')")
    @PutMapping("update/email/{id}/{newEmail}")
    public UserDTO updateUserEmail(@RequestHeader String Authorization, @PathVariable String newEmail) {
        int id = jwtValidator.getUserId(Authorization.substring(7));
        UserDTO user = this.userService.updateEmailById(id, newEmail);
        return user;
    }

    @PreAuthorize("isAuthenticated()" ) //or hasAuthority('ADMIN')")
    @PutMapping("update/notes/{id}/{newNotes}")
    public UserDTO updateUserNotes(@RequestHeader String Authorization, @PathVariable String newNotes) {
        int id = jwtValidator.getUserId(Authorization.substring(7));
        UserDTO user = this.userService.updateNotesById(id, newNotes);
        return user;
    } 
}
