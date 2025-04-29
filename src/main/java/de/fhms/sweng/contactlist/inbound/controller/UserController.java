package de.fhms.sweng.contactlist.inbound.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.inbound.mapping.userMapper;
import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.model.ExceptionModel.NotFoundException;
import de.fhms.sweng.contactlist.model.Services.UserService;

//Post für neue ressorce
//put um neue ressource updaten 

@RestController
@RequestMapping("/rest/user")
public class UserController {
    
    private UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    
    @PostMapping("registerUser/{id}")
    public void registerUser(@RequestBody UserDTO newUser) {
        try {
        this.userService.registerUser(userMapper.toEntity(newUser));
        } catch (NotFoundException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage(), e);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Unbekannter Fehler", e);
        }  
    }

    @PostMapping("loginUser/{id}")
    public UserDTO loginUser(@RequestBody UserDTO newUser) {
       try { User user = this.userService.loginUser(userMapper.toEntity(newUser));
        return userMapper.toDTO(user); 
       } catch (NotFoundException e) {
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage(), e);
    } catch (Exception e) {
        throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Unbekannter Fehler", e);
     }  
    }

    //TODO MACHT FAXXEN WEIL IRGENDWIE MIT TRY CATCH KP BRO?
    @DeleteMapping("deleteUser/{id}")
    public void deleteUser(@PathVariable Integer id) {
       try { this.userService.deleteUserById(id); 
       
        } catch (NotFoundException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage(), e);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Unbekannter Fehler", e);
        } 
    }
    
    
    
    //GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS
    //GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS
     //GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS
      //GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS
       //GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS
        //GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS
         //GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS GET-METHODS

    @GetMapping("/getOneUser/{id}")
    public UserDTO getOneUser(@PathVariable Integer id) {
        try {
            User user = this.userService.getOneUserById(id);
            return userMapper.toDTO(user);
        } catch (NotFoundException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage(), e);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Unbekannter Fehler", e);
        }    
    }


    
    @GetMapping("getUserFirstName/{id}")
    public String getUserFirstName(@PathVariable Integer id) {
        try {
           String userFirsName = this.userService.getFirstNameById(id);
            return userFirsName;
        } catch (NotFoundException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage(), e);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Unbekannter Fehler", e);
        }
    }

    @GetMapping("getUserLastName/{id}")
    public String getUserLastName(@PathVariable Integer id) {
        try {
            String userLastName = this.userService.getLastNameById(id);
            return userLastName;
        } catch (NotFoundException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage(), e);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Unbekannter Fehler", e);
        }
    }

    @GetMapping("getUserFullName/{id}")
    public String getUserFullName(@PathVariable Integer id) {
        try {
        String userFullName = this.userService.getFullnameById(id);
        return userFullName; 
     } catch (NotFoundException e) {
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage(), e);
    } catch (Exception e) {
        throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Unbekannter Fehler", e);
    }
    
    }

    @GetMapping("getUserAge/{id}")
    public int getUserAge(@PathVariable Integer id) {
        try {
            int userAge = this.userService.getAgeById(id);
            return userAge;
        } catch (NotFoundException e) {
            e.printStackTrace();
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage(), e);
        } catch (Exception e) {
            e.printStackTrace();
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Unbekannter Fehler", e);
        }
    }

    @GetMapping("getUserBirthday/{id}")
    public String getUserBirthday(@PathVariable Integer id) {
        try {
            String userBirthday = this.userService.getBrithdayById(id);
            return userBirthday;
            
        } catch (NotFoundException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage(), e);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Unbekannter Fehler", e);
        }
        
    }

    @GetMapping("getUserEmail/{id}")
    public String getUserEmail(@PathVariable Integer id) {
        try {
            String userEmail = this.userService.getEmailById(id);
            return userEmail;
        } catch (NotFoundException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage(), e);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Unbekannter Fehler", e);
        }
    }

    @GetMapping("getUserNumber/{id}")
    public String getUserNumber(@PathVariable Integer id) {
        try {
            String userNumber = this.userService.getNumberById(id);
            return userNumber;
        } catch (NotFoundException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage(), e);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Unbekannter Fehler", e);
        }
    }

    @GetMapping("getUserNotes/{id}")
    public String getUserNotes(@PathVariable Integer id) {
        try {
        String userNotes = this.userService.getNotesById(id);
        return userNotes;
        } catch (NotFoundException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage(), e);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Unbekannter Fehler", e);
        }
    }

    //PUT (UPDATE) PUT (UPDATE) PUT (UPDATE) PUT (UPDATE) PUT (UPDATE) PUT (UPDATE) PUT (UPDATE) PUT (UPDATE)
     //PUT (UPDATE) PUT (UPDATE) PUT (UPDATE) PUT (UPDATE) PUT (UPDATE) PUT (UPDATE) PUT (UPDATE) PUT (UPDATE)
      //PUT (UPDATE) PUT (UPDATE) PUT (UPDATE) PUT (UPDATE) PUT (UPDATE) PUT (UPDATE) PUT (UPDATE) PUT (UPDATE)
       //PUT (UPDATE) PUT (UPDATE) PUT (UPDATE) PUT (UPDATE) PUT (UPDATE) PUT (UPDATE) PUT (UPDATE) PUT (UPDATE)
        //PUT (UPDATE) PUT (UPDATE) PUT (UPDATE) PUT (UPDATE) PUT (UPDATE) PUT (UPDATE) PUT (UPDATE) PUT (UPDATE)


    @PutMapping("/user/{id}")
    public void updateUser(@PathVariable int id, @RequestBody UserDTO dto) {
    try {
        userService.updateUser(id, userMapper.toEntity(dto));
    } catch (NotFoundException e) {
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage(), e);
    } catch (Exception e) {
        throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Unbekannter Fehler", e);
    }
}

    @PutMapping("update/firstname/{id}/{newFirstName}")
    public UserDTO updateUserFirstName(@PathVariable Integer id,  @PathVariable String newFirstName) {
       try { User user = this.userService.updateFirstNameById(0, newFirstName);
        return userMapper.toDTO(user); 

    } catch (NotFoundException e) {
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage(), e);
    } catch (Exception e) {
        throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Unbekannter Fehler", e);
    }

    }


    @PutMapping("update/lastname/{id}/{newLastName}")
    public UserDTO updateUserLastName(@PathVariable Integer id,  @PathVariable String newLastName) {
        try { User user = this.userService.updateLastNameById(0, newLastName);
        return userMapper.toDTO(user); 

        } catch (NotFoundException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage(), e);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Unbekannter Fehler", e);
        }
    }

    @PutMapping("update/lastname/{id}/{newFirstName}/{newLastName}")
    public UserDTO updateUserFullName(@PathVariable Integer id, @PathVariable String newFirstName, @PathVariable String newLastName) {
       try { User user = this.userService.updateFullNameById(0, newFirstName, newLastName);
        return userMapper.toDTO(user);
       
        } catch (NotFoundException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage(), e);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Unbekannter Fehler", e);
        }
    }

    @PutMapping("update/lastname/{id}/{FullName}")
    public UserDTO updateUserAge(@PathVariable Integer id, @PathVariable Integer newAge ) {
       try { User user = this.userService.updateAgeById(0, newAge);
        return userMapper.toDTO(user);

     } catch (NotFoundException e) {
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage(), e);
    } catch (Exception e) {
        throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Unbekannter Fehler", e);
    }

    }

    @PutMapping("update/birthday/{id}/{newBirthday}")
    public UserDTO updateUserBirthday(@PathVariable Integer id, @PathVariable String newBirthday) {
        try { User user = this.userService.updateBirthdayById(id, newBirthday);
        return userMapper.toDTO(user); 

     } catch (NotFoundException e) {
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage(), e);
    } catch (Exception e) {
        throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Unbekannter Fehler", e);
    }
    }

    @PutMapping("update/number/{id}/{newNumber}")
    public UserDTO updateUserNumber(@PathVariable Integer id, @PathVariable String newNumber) {
        try { User user = this.userService.updateNumberById(id, newNumber);
        return userMapper.toDTO(user);
    
    } catch (NotFoundException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage(), e);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Unbekannter Fehler", e);
        }
    }

    @PutMapping("update/email/{id}/{newEmail}")
    public UserDTO updateUserEmail(@PathVariable Integer id, @PathVariable String newEmail) {
        try { User user = this.userService.updateEmailById(id, newEmail);
        return userMapper.toDTO(user);

     } catch (NotFoundException e) {
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage(), e);
     } catch (Exception e) {
        throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Unbekannter Fehler", e);
     }
    }

    
    //TODO hier noch JWT hinzufügen !!
    /* 
    @PutMapping("update/password/{id}/{newPassword}")
    public UserDTO updateUserPassword(@PathVariable Integer id, @PathVariable String newPassword) {
        User user = this.userService.updatePasswordById(id, newPassword);
        return UserMapper.toDto(user);
    } */

    
    @PutMapping("update/notes/{id}/{newNotes}")
    public UserDTO updateUserNotes(@PathVariable Integer id, @PathVariable String newNotes) {
       try { User user = this.userService.updateNotesById(id, newNotes);
        return userMapper.toDTO(user);

     } catch (NotFoundException e) {
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage(), e);
     } catch (Exception e) {
        throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Unbekannter Fehler", e);
     }
    }
    

}