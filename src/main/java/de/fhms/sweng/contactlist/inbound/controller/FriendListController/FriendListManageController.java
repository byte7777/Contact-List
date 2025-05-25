package de.fhms.sweng.contactlist.inbound.controller.FriendListController;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import de.fhms.sweng.contactlist.inbound.dto.FriendListDTO;
import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.Services.FriendListService.ManageFriendListService;

@Controller
@RequestMapping("/rest/friendList")
public class FriendListManageController {

    private ManageFriendListService friendListService;
   
    @PreAuthorize("#id == authentication.principal.id or hasAuthority('ADMIN')" )
    @PutMapping("/add-Friend/{id}")
    public FriendListDTO addFriendToFriendList(@PathVariable Integer id, @RequestBody UserDTO newFriend) {
           return friendListService.addUserToFriendListFromId(id, newFriend);
    }

    @PreAuthorize("#id == authentication.principal.id or hasAuthority('ADMIN')" )
    @PutMapping("/add-Friends/{id}")
    public FriendListDTO addManyFriendsFromFriendList(@PathVariable Integer id, @RequestBody List<UserDTO> newFriends) {
       return friendListService.addManyUserToFriendListFromId(id, newFriends);
    }
    
    @PreAuthorize("#id == authentication.principal.id or hasAuthority('ADMIN')" )
    @DeleteMapping("/remove-Friend/{id}")
    public void removeFriendToFrinedList(@PathVariable Integer id, @RequestBody UserDTO oldFriend) {
       this.friendListService.deleteUserFromFriendListFromId(id, oldFriend);
    }

    @PreAuthorize("#id == authentication.principal.id or hasAuthority('ADMIN')" )
    @DeleteMapping("/remove-Friends/{id}")
    public void removeManyFriendsFromFriendList(@PathVariable Integer id, @RequestBody List<UserDTO> newFriends) {
      this.friendListService.deleteManyUserFromFriendListFromId(id, newFriends);
   }




}
