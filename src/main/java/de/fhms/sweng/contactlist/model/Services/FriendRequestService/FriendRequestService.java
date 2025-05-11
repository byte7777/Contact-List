package de.fhms.sweng.contactlist.model.Services.FriendRequestService;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PutMapping;

import de.fhms.sweng.contactlist.inbound.dto.FriendRequestDTO;
import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.FriendRequest;
import de.fhms.sweng.contactlist.model.FriendRequestStatus;
import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.model.Exception.AlreadyExisits;
import de.fhms.sweng.contactlist.model.Exception.NotFoundException;
import de.fhms.sweng.contactlist.outbound.FriendRequestRepository;
import de.fhms.sweng.contactlist.outbound.UserRepository;
import de.fhms.sweng.contactlist.outbound.friendListRepository;

@Service
public class FriendRequestService {
    
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private FriendRequestRepository friendRequestRepository;
    @Autowired
    private friendListRepository friendListRepository;

    public FriendRequestDTO sendFriendRequest(UserDTO senderDTO, UserDTO revciverDTO) {
       
        User sender = userRepository.findById(senderDTO.getId())
        .orElseThrow(() -> new NotFoundException("Sender not Found"));

        User receiver = userRepository.findById(revciverDTO.getId())
        .orElseThrow(() -> new NotFoundException("Receiver not Found"));

        if (sender.equals(receiver)) throw new IllegalArgumentException("Sender and Receiver cannot be the same User");

        //check if FR was already sended or both are already friends
        checkIfFriendshipExists(sender, receiver);

        //build new Friend Request
        FriendRequest newRequest = new FriendRequest();
        newRequest.setSender(sender);
        newRequest.setReceiver(receiver);  
        newRequest.setFriendRequestStatus(FriendRequestStatus.PENDING);

        friendRequestRepository.save(newRequest);
        return createDTO(newRequest);
    }

    public FriendRequestDTO cancelFriendRequest(FriendRequestDTO friendRequestDTO) {
        FriendRequest friendRequest = friendRequestRepository.findById(friendRequestDTO.getId())
        .orElseThrow(() -> new NotFoundException("Friend request was not found"));

        if(friendRequest == null) throw new NotFoundException("The Friend request was not found");
        friendListRepository.deleteById(friendRequest.getId());
        friendRequest.setFriendRequestStatus(FriendRequestStatus.DECLIEND);
        return createDTO(friendRequest);
    }

    

    public void acceptFriendRequest(FriendRequest friendRequest) {
        //TO DO?
    }

   

    private void checkIfFriendshipExists(User sender, User receiver) {
        // 1. Prüfung: Besteht bereits eine Freundschaftsanfrage in irgendeiner Richtung?
        Optional<FriendRequest> existingRequest = friendRequestRepository.findBetweenUsers(sender, receiver);
        if (existingRequest.isPresent()) {
            throw new AlreadyExisits("A friend request already exists between these users.");
        }
    
        // 2. Prüfung: Besteht bereits eine Freundschaft (z. B. über FriendList)?
        boolean alreadyFriends = friendListRepository.existsByOwnerAndFriend(sender, receiver)
                              || friendListRepository.existsByOwnerAndFriend(receiver, sender);
    
        if (alreadyFriends) {
            throw new AlreadyExisits("These users are already friends.");
        }
    }
    


    private FriendRequestDTO createDTO(FriendRequest entity) {
        FriendRequestDTO dto = new FriendRequestDTO();
        dto.setId(entity.getId());
        dto.setSenderId(entity.getSender().getId());
        dto.setReceiverId(entity.getReceiver().getId());
        dto.setFriendRequestStatus(entity.getFriendRequestStatus());
        return dto;
    }

    private FriendRequest createEntity(FriendRequestDTO dto, User sender, User receiver) {
        FriendRequest entity = new FriendRequest();
        entity.setId(dto.getId());
        entity.setSender(sender);
        entity.setReceiver(receiver);
        entity.setFriendRequestStatus(dto.getFriendRequestStatus());
        return entity;
    }


}
