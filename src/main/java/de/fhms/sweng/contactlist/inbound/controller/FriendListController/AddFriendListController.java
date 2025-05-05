package de.fhms.sweng.contactlist.inbound.controller.FriendListController;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import de.fhms.sweng.contactlist.Inbound.dto.FriendListDTO;
import de.fhms.sweng.contactlist.Inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.FriendList;
import de.fhms.sweng.contactlist.model.Services.FriendListService.AddDeleteFriendListService;

public class AddFriendListController {

      private AddDeleteFriendListService FriendListService;

    @PutMapping("/add-Friend")
    public FriendListDTO addFriendToFriendList(@PathVariable Integer id, @RequestBody UserDTO newFriend) {
           return FriendListService.addUserToFriendListFromId(id, newFriend);
    }


}
