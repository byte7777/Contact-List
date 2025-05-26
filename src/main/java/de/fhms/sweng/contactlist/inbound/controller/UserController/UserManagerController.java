package de.fhms.sweng.contactlist.inbound.controller.UserController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;

import de.fhms.sweng.contactlist.inbound.Security.JwtProvider;
import de.fhms.sweng.contactlist.inbound.Security.JwtValidator;
import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.Role;
import de.fhms.sweng.contactlist.model.Services.UserServices.UserManageService;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/rest/users")
class UserManagerController {

    @Autowired
    private UserManageService userService;
    @Autowired
    private JwtProvider jwtProvider;
    @Autowired
    private JwtValidator jwtValidator;
     
    @PostMapping("/register")
    public String registerUser(@RequestBody @Valid UserDTO newUser) {
        this.userService.registerUser(newUser);
        return jwtProvider.createJwt(newUser.getEmail(), Role.USER);
    }
     
    @PostMapping("/login")
    public String loginUser(@RequestBody String userEmail, @RequestBody String password) {
      Role role = userService.loginUser(userEmail, password);
      return jwtProvider.createJwt(userEmail, role);
    }

    //via #id == authentication.principal.id kann ein User sich nur mit seiner eigen id die methode aufrufen und kein anderer Benutzer
    // #id ist die id von aufruf, also vom path und die auth...prin... .id ist das aus dem JWT -> damit kann man dann nur die Funktion für sich selber
    /**
     * 
     * @param pw
     * @param id
     * @return
     */
    //@PreAuthorize("#id == authentication.principal.id" ) //or hasAuthority('ADMIN')")
    @PreAuthorize("isAuthenticated()")
    @PutMapping("/change-pw/")
    public String changePW(@RequestHeader String Authorization, @RequestBody String pw) {
      int id = jwtValidator.getUserId(Authorization.substring(7));
       userService.changePw(pw, id);
       return "Passwort wurde erfolgreich geändert ";
       //TODO -> Maybe Response Entity bauen, 
       //um hier bspw auch zu schicken, dass das PW erfolgreich geändert wurde 
    }
    //TODO nochmal anschauen, ob es sinnmacht sich die id aus dem JWT zu holen und durch pfad

    //or hasAuthority('ADMIN')")
    @PreAuthorize("isAuthenticated() or hasAuthority('ADMIN')" ) 
    @PutMapping("/premium/")
    public UserDTO addPremium(@RequestHeader String Authorization) {
      int id = jwtValidator.getUserId(Authorization.substring(7));
      return this.userService.addPremiumToUserById(id);
    }
    

}