
package de.fhms.sweng.contactlist.inbound.controller.UserController;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import de.fhms.sweng.contactlist.inbound.Security.CustomUserDetails;
import de.fhms.sweng.contactlist.inbound.Security.JwtValidator;
import de.fhms.sweng.contactlist.inbound.dto.AddressDTO;
import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.Services.AddressService.ManageAddressService;
import de.fhms.sweng.contactlist.model.Services.UserServices.UserGetService;

@RestController
@RequestMapping("/rest/user/search")
public class SearchUserController {

    @Autowired
    private UserGetService userGetService;
    @Autowired
    private ManageAddressService addressService;
    @Autowired
    private JwtValidator jwtValidator;

    //single User 
    
    @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ADMIN'))") //or hasAuthority('ADMIN')")
    @GetMapping("/getOne/")
    public UserDTO findUserById(Authentication authorization) { //@RequestHeader String Authorization
       CustomUserDetails userDetails = (CustomUserDetails) authorization.getPrincipal();
        int id = userDetails.getId();
        return userGetService.getOneUserById(id);
    }

    @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ADMIN'))")
    @GetMapping("/get/")
    public UserDTO findUsersByEmail(Authentication authorization) {
        CustomUserDetails userDetails = (CustomUserDetails) authorization.getPrincipal();
        String email = userDetails.getEmail();
        return userGetService.getOneUserByEmail(email);
    }

    @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ADMIN'))")
    @GetMapping("/adress")
    public AddressDTO getUserAdressById(Authentication authorization) {
        CustomUserDetails userDetails = (CustomUserDetails) authorization.getPrincipal();
        int id = userDetails.getId();
        return addressService.getAddressById(id);
    }

    //admin site //admin site //admin site //admin site //admin site //admin site //admin site 

  //  @PreAuthorize("hasAuthority('ADMIN')")
    @GetMapping("/admin/getOne/{id}")
    public UserDTO findUserByIdAdmin(@PathVariable int id) { //@RequestHeader String Authorization
        return userGetService.getOneUserById(id);
    }

    @PreAuthorize("hasAuthority('ADMIN'))")
    @GetMapping("/adress/admin/")
    public AddressDTO getUserAdressByIdAdmin(@PathVariable int id) {
        return addressService.getAddressById(id);
    }
    
    //More User //More User ////More User ////More User ////More User ////More User ////More User ////More User ////More User ////More User //

    @PreAuthorize("hasAuthority('ADMIN')" ) 
    @GetMapping("/all/{firstname}")
    public List<UserDTO> getAllUsersWithFirstName(@PathVariable String fristname) {
        return this.userGetService.getAllUsersWithFirstName(fristname);
    }

    @PreAuthorize("hasAuthority('ADMIN')" ) 
    @GetMapping("/all/{lastname}")
    public List<UserDTO> getAllUsersWithLastName(@PathVariable String lastname) {
        return this.userGetService.getAllUsersWithLastName(lastname);
    }

    @PreAuthorize("hasAuthority('ADMIN')" ) 
    @GetMapping("/all/{age}")
    public List<UserDTO> getAllUsersWithAge(@PathVariable Integer age) {
        return this.userGetService.getAllUsersWithAge(age);
    }

    @PreAuthorize("hasAuthority('ADMIN')" ) 
    @GetMapping("/all/{birthday}")
    public List<UserDTO> getAllUsersWithBirthday(@PathVariable String birthday) {
        return this.userGetService.getAllUsersWithBrithday(birthday);
    }

    @PreAuthorize("hasAuthority('ADMIN')" ) 
    @GetMapping("/all/{email}")
    public UserDTO getUsersWithEmail(@PathVariable Integer id) {
        return this.userGetService.getEmailById(id);
    }

    @PreAuthorize("hasAuthority('ADMIN')" ) 
    @GetMapping("/all/{number}")
    public List<UserDTO> getAllUsersWithNumber(@PathVariable String number) {
        return this.userGetService.getAllUsersWithNumber(number);
    }

    //TODO anpassen das so machen das man nur die Notizen sieht die man auch sehen sollte 
    @PreAuthorize("isAuthenticated() or hasAuthority('ADMIN')" )
    @GetMapping("/getUserNotes/{id}")
    public UserDTO getUsersNotes(@RequestHeader String Authorization) {
        int id = jwtValidator.getUserId(Authorization.substring(7));
        return this.userGetService.getNotesById(id);
    } 
}
