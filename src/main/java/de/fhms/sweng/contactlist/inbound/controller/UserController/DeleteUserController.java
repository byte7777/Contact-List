package de.fhms.sweng.contactlist.inbound.controller.UserController;

import org.apache.tomcat.util.http.parser.Authorization;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.core.Authentication;

import de.fhms.sweng.contactlist.inbound.Security.CustomUserDetails;
import de.fhms.sweng.contactlist.inbound.Security.JwtValidator;
import de.fhms.sweng.contactlist.model.Services.UserServices.UserDeleteService;

@RestController
@RequestMapping("/rest/user")
public class DeleteUserController {
    
    @Autowired
    private UserDeleteService userService;
    @Autowired
    private JwtValidator jwtValidator;

    //TODO ADD CUSTOM USER ONLY FOR A POSTMAN TEST THAT IS MISSING FOR THIS API !!!
    
    @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))") 
    @DeleteMapping("/deleteUser")
    public void deleteUserById(Authentication authentication) {
        //int userID = jwtValidator.getUserId(authentication.substring(7));
      //  CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
      //  int userId = userDetails.getId();
      //  this.userService.deleteUserById(userId);
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        int userId = userDetails.getId();
        userService.deleteUserById(userId);
    }

    @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @DeleteMapping("/deleteUser/email")
    public void deleteUseByEmail(Authentication authentication) {
       CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
       String email = userDetails.getUsername(); 
        this.userService.deleteUserByEmail(email);
    } 
}
