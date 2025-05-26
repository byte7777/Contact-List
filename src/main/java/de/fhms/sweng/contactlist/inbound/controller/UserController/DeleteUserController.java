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

import de.fhms.sweng.contactlist.inbound.Security.JwtValidator;
import de.fhms.sweng.contactlist.model.Services.UserServices.UserDeleteService;

@RestController
@RequestMapping("/rest/user")
public class DeleteUserController {
    
    @Autowired
    private UserDeleteService userService;
    @Autowired
    private JwtValidator jwtValidator;
    
    @PreAuthorize("#id == authentication.principal.id or hasAuthority('ADMIN')" ) 
    @DeleteMapping("/deleteUser/id/")
    public void deleteUserById(@RequestHeader String Authentication) {
        int userID = jwtValidator.getUserId(Authentication.substring(7));
        this.userService.deleteUserById(userID);
    }

    @PreAuthorize("isAuthenticated() or hasAuthority('ADMIN')" ) 
    @DeleteMapping("/deleteUser/email")
    public void deleteUseByEmail(@RequestHeader String Authentication) {
        String email = jwtValidator.getUserEmail(Authentication.substring(7));;
        this.userService.deleteUserByEmail(email);
    } 
}
