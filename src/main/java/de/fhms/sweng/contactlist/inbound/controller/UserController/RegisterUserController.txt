package de.fhms.sweng.contactlist.Inbound.controller.UserController;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import de.fhms.sweng.contactlist.Inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.Services.UserServices.UserRegisterService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/rest/user")
public class RegisterUserController {

     private UserRegisterService userService;
     
          @PostMapping("/register")
         public void registerUser(@RequestBody @Valid UserDTO newUser) {
             this.userService.registerUser(newUser);
    }
}
