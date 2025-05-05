package de.fhms.sweng.contactlist.inbound.controller.UserController;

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
     
    @DeleteMapping("/deleteUser/{id}")
    public void deleteUserById(@RequestBody UserDTO oldUser) {
        this.userService.deleteUserById(oldUser.getId());
    }

    @DeleteMapping("/deleteUser/{email}")
    public void deleteUseByEmail(@RequestBody de.fhms.sweng.contactlist.inbound.dto.UserDTO oldUser) {
        this.userService.deleteUserByEmail(oldUser.getEmail());
    }
}
