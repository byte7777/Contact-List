package de.fhms.sweng.contactlist.inbound.controller.UserController;

import org.springframework.boot.autoconfigure.security.oauth2.resource.OAuth2ResourceServerProperties.Jwt;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import de.fhms.sweng.contactlist.inbound.Security.JwtProvider;
import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.Services.UserServices.UserManageService;
import de.fhms.sweng.contactlist.model.Role;
import de.fhms.sweng.contactlist.model.User;


import jakarta.validation.Valid;

@Controller
@RequestMapping("/rest/users")
class UserManagerController {

    private UserManageService userService;
    private JwtProvider jwtProvider;
     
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

    @PutMapping("/change-pw/{pw}")
    public String changePW(@RequestBody String pw) {
       // userService.changePw(pw);
       return null;
    }


}