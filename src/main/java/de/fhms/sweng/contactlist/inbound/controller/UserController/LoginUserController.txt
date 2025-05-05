package de.fhms.sweng.contactlist.Inbound.controller.UserController;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import de.fhms.sweng.contactlist.Inbound.dto.UserDTO;

public class LoginUserController {
    
    @PostMapping("loginUser/{id}")
    public UserDTO loginUser(@RequestBody UserDTO newUser) {
       return null; //TODO
    }
}
