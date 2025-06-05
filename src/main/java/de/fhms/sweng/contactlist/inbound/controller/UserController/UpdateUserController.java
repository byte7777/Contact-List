package de.fhms.sweng.contactlist.inbound.controller.UserController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import de.fhms.sweng.contactlist.inbound.Security.CustomUserDetails;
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
    
   @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @PutMapping("update/firstname/{newFirstName}")
    public UserDTO updateUserFirstName(Authentication authorization, @PathVariable String newFirstName) {
        CustomUserDetails userDetails = (CustomUserDetails) authorization.getPrincipal();
        int id = userDetails.getId();
        UserDTO user = this.userService.updateFirstNameById(id, newFirstName);
        return user;
    }

   @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
   @PutMapping("update/lastname/{newLastName}")
    public UserDTO updateUserLastName(Authentication authentication, @PathVariable String newLastName) {
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        int id = userDetails.getId();
        return this.userService.updateLastNameById(id, newLastName);
    }

    /* 
    @PutMapping("update/lastname/{id}/{newFirstName}/{newLastName}")
    public UserDTO updateUserFullName(@PathVariable Integer id, @PathVariable String newFirstName, @PathVariable String newLastName) {
        UserDTO user = this.userService.updateFullNameById(0, newFirstName, newLastName);
        return user;
    }*/
     
    @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @PutMapping("update/age/{newAge}")
    public UserDTO updateUserAge(Authentication authentication, @PathVariable Integer newAge) {
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        int id = userDetails.getId();
        return this.userService.updateAgeById(id, newAge);
    }


    @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @PutMapping("update/birthday/{birthday:.+}")
    public UserDTO updateUserBirthday(Authentication authentication, @PathVariable String birthday) {
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        int id = userDetails.getId();
        return this.userService.updateBirthdayById(id, birthday);
    }


    @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @PutMapping("update/number/{newNumber}")
    public UserDTO updateUserNumber(Authentication authentication, @PathVariable String newNumber) {
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        int id = userDetails.getId();
        return this.userService.updateNumberById(id, newNumber);
    }

    //TODO soll man wirklich immer seine email ändern können?
    @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @PutMapping("update/email/{newEmail}")
    public UserDTO updateUserEmail(Authentication authentication, @PathVariable String newEmail) {
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        int id = userDetails.getId();
        return this.userService.updateEmailById(id, newEmail);
    }


    @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @PutMapping("update/notes/{newNotes}")
    public UserDTO updateUserNotes(Authentication authentication, @PathVariable String newNotes) {
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        int id = userDetails.getId();
        return this.userService.updateNotesById(id, newNotes);
    }

}
