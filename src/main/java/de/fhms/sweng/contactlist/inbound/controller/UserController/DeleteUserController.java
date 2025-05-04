package de.fhms.sweng.contactlist.Inbound.controller.UserController;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import de.fhms.sweng.contactlist.Inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.Services.UserServices.UserDeleteService;

@RestController
@RequestMapping("/rest/user")
public class DeleteUserController {
    
    private UserDeleteService userService;
     
        @DeleteMapping("deleteUser/{id}")
        public void registerUser(@RequestBody UserDTO oldUser) {
            this.userService.deleteUserById(oldUser.getId());
    }
}
