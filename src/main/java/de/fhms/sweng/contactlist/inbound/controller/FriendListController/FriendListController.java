package de.fhms.sweng.contactlist.Inbound.controller.FriendListController;

import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import de.fhms.sweng.contactlist.inbound.dto.FriendListDTO;
import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.inbound.mapping.FriendListMapper;
import de.fhms.sweng.contactlist.inbound.mapping.userMapper;
import de.fhms.sweng.contactlist.model.FriendList;
import de.fhms.sweng.contactlist.model.ExceptionModel.NotFoundException;
import de.fhms.sweng.contactlist.model.Services.FriendListService;

@RestController
@RequestMapping("/rest/friendlist")
public class FriendListController {
    
    private FriendListService FriendListService;

    @PutMapping("/add-Friend")
    public FriendListDTO addFriendToFriendList(@PathVariable Integer id, @RequestBody UserDTO newFriend) {
           FriendList friendList = this.FriendListService.addUserToFriendListFromId(id, userMapper.toEntity(newFriend));
           return FriendListMapper.toDTO(friendList);
    }

    @DeleteMapping("delete-Friend")
    public void deleteFriendFromFriendLis(@PathVariable Integer id, @RequestBody UserDTO oldFriend) {
        try {
            this.FriendListService.deleteUserFromFriendListFromId(id, userMapper.toEntity(oldFriend));

           
        } catch (NotFoundException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage(), e);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Unbekannter Fehler", e);
        }  
        }







    }

    /*
     * public void registerUser(@RequestBody UserDTO newUser) {
        try {
        this.userService.registerUser(userMapper.toEntity(newUser));
        } catch (NotFoundException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage(), e);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Unbekannter Fehler", e);
        }  
    }
     */

