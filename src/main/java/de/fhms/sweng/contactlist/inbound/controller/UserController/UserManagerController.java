package de.fhms.sweng.contactlist.inbound.controller.UserController;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.Services.UserServices.UserManageService;


import jakarta.validation.Valid;

@Controller
@RequestMapping("/rest/user")
class UserManagerController {

    private UserManageService userService;
     
    @PostMapping("/register")
    public void registerUser(@RequestBody @Valid UserDTO newUser) {
        this.userService.registerUser(newUser);
    }

    @PostMapping("/loginUser/{id}")
    public UserDTO loginUser(@RequestBody UserDTO newUser) {
       return null; //TODO
    }

    @PutMapping("/change-pw/{pw}")
    public UserDTO changePW(@RequestBody String pw) {
        return null; //TODO
    }


}