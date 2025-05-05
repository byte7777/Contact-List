package de.fhms.sweng.contactlist.inbound.controller.UserController;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.Services.UserServices.UserDeleteService;
import de.fhms.sweng.contactlist.model.Services.UserServices.UserRegisterService;
import jakarta.validation.Valid;

class UserManagerController {

    private UserRegisterService userService;
     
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
        return null; 
    }


}