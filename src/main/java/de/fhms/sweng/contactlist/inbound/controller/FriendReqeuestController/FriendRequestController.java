package de.fhms.sweng.contactlist.inbound.controller.FriendReqeuestController;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import de.fhms.sweng.contactlist.inbound.dto.FriendRequestDTO;
import de.fhms.sweng.contactlist.model.Services.FriendRequestService.FriendRequestService;

@RestController
@RequestMapping("/rest/friendRequest")
public class FriendRequestController {
    
    @Autowired
    private FriendRequestService friendRequestService;
    
    //maybe to do add #id == authentication.principal.id ? aber das nicht schlimm ig 
    //TODO ADD POSTMAN
    @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @PutMapping("/add/{senderID}/{receiverID}")
   // public FriendRequestDTO sendFriendRequest(@RequestBody FriendRequestDTO friendRequestDTO) {
   public FriendRequestDTO sendFriendRequest(Authentication authorization, @PathVariable int senderID, @PathVariable int receiverID) {
        return friendRequestService.sendFriendRequest(senderID, receiverID);
    }

    //TODO ADD POSTMAN
    @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @PutMapping("/cancel")
    public String cancelFriendRequest(@RequestBody FriendRequestDTO friendRequestDTO) {
        return friendRequestService.cancelFriendRequest(friendRequestDTO);
    }

     //TODO ADD POSTMAN
    @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @PutMapping("/accept")
    public FriendRequestDTO acceptFriendRequest(@RequestBody FriendRequestDTO friendRequestDTO) {
        return friendRequestService.acceptFriendRequest(friendRequestDTO);
    }

     //TODO ADD POSTMAN
    @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @PutMapping("/get/{id}")
    public List<FriendRequestDTO> getAllFriendRequestForOneUser(@PathVariable int id) {
        return friendRequestService.getAllFriendRequestForOneUser(id);
    }
    
}
