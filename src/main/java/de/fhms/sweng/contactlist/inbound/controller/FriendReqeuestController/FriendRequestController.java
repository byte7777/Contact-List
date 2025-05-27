package de.fhms.sweng.contactlist.inbound.controller.FriendReqeuestController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import de.fhms.sweng.contactlist.inbound.dto.FriendRequestDTO;
import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.Services.FriendRequestService.FriendRequestService;

@RestController
@RequestMapping("/rest/friendRequest")
public class FriendRequestController {
    
    @Autowired
    private FriendRequestService friendRequestService;
    
    //maybe to do add #id == authentication.principal.id ? aber das nicht schlimm ig 
    @PreAuthorize("hasAnyAuthority('USER', 'ADMIN')")
    @PutMapping("/add")
    public FriendRequestDTO sendFriendRequest(@RequestBody UserDTO sender, @RequestBody UserDTO receiver) {
        return friendRequestService.sendFriendRequest(sender, receiver);
    }

    @PreAuthorize("hasAnyAuthority('USER', 'ADMIN')")
    @PutMapping("/cancel")
    public void cancelFriendRequest(FriendRequestDTO friendRequestDTO) {
        this.friendRequestService.cancelFriendRequest(friendRequestDTO);
    }

    @PreAuthorize("hasAnyAuthority('USER', 'ADMIN')")
    @PutMapping("/accept")
    public void acceptFriendRequest(FriendRequestDTO friendRequestDTO) {
        this.friendRequestService.acceptFriendRequest(friendRequestDTO);
    }
    
}
