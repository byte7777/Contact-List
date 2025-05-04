import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import de.fhms.sweng.contactlist.inbound.dto.UserRegisterDto;

@RestController
@RequestMapping("/rest/user")
public class RegisterUserController {

     @PostMapping("user/")
    public void registerUser(@RequestBody UserRegisterDto newUser) {
        this.userService.registerUser(newUser);
    }
}
