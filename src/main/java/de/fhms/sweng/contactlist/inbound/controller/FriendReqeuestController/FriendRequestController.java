package de.fhms.sweng.contactlist.inbound.controller.FriendReqeuestController;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import de.fhms.sweng.contactlist.model.Services.FriendRequestService.FriendRequestService;

@Controller
@RequestMapping("/rest/friendRequest")
public class FriendRequestController {
    
    private FriendRequestService friendRequestService;

    @PutMapping("/add")
    public void sendFriendRequest() {

    }

    @PutMapping("/cancel")
    public void cancelFriendRequest() {
        
    }

    
    @PutMapping("/accept")
    public void acceptFriendRequest() {

    }

    @PutMapping("/deny")
    public void denyFriendRequest() {
        
    }



}
