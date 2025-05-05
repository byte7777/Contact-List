package de.fhms.sweng.contactlist.inbound.controller.FriendListController;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import de.fhms.sweng.contactlist.inbound.dto.FriendListDTO;
import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.Services.FriendListService.GetFriendListService;

@Controller
@RequestMapping("/rest/friendList")
public class FriendListSearchController {
    
    private GetFriendListService friendListService; 

    @GetMapping("/getOneFriend/{idUser}/{idFriend}")
    public UserDTO getOneFriendFromFriendList(@PathVariable int idUser, @PathVariable int idFriend){
        return friendListService.getOneFriendFromFriendListById(idUser, idFriend);
    }

    @GetMapping("/getAll/{idUser}")
    public List<UserDTO> getAllFriendFromFriendList(@PathVariable int idUser){
        return friendListService.getAllFriendsById(idUser);
    }

    @GetMapping("/isFriends/{idUser}/{idUserFriend}") 
    public boolean isFriend(@PathVariable int idUser, @PathVariable int idUserFriend) {
        return friendListService.checkIfAreFriends(idUser, idUserFriend);
    }

    @GetMapping("/getAll/{firstname}/{lastname}") 
    public List<UserDTO> getAllFriendsFromFriendList(@PathVariable int idUser, @PathVariable String firstname, @PathVariable String lastname) {
        return friendListService.findAllFriendsWithName(idUser, firstname, lastname);
    }

}
