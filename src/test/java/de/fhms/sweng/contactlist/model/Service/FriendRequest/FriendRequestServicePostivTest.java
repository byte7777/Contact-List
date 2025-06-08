package de.fhms.sweng.contactlist.model.Service.FriendRequest;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import de.fhms.sweng.contactlist.inbound.dto.FriendRequestDTO;
import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.FriendRequest;
import de.fhms.sweng.contactlist.model.FriendRequestStatus;
import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.model.Exception.AlreadyExisitsException;
import de.fhms.sweng.contactlist.model.Exception.NotFoundException;
import de.fhms.sweng.contactlist.model.Services.FriendListService.ManageFriendListService;
import de.fhms.sweng.contactlist.model.Services.FriendRequestService.FriendRequestService;
import de.fhms.sweng.contactlist.outbound.FriendListRepository;
import de.fhms.sweng.contactlist.outbound.FriendRequestRepository;
import de.fhms.sweng.contactlist.outbound.UserRepository;

@ExtendWith(MockitoExtension.class)
class FriendRequestServicePostivTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private FriendRequestRepository friendRequestRepository;

    @Mock
    private FriendListRepository friendListRepository;

    @Mock
    private ManageFriendListService friendListService;

    @InjectMocks
    private FriendRequestService friendRequestService;

    @Test
    void testSendFriendRequest_Success() {
        User sender = new User();
        sender.setId(1);

        User receiver = new User();
        receiver.setId(2);

        UserDTO senderDTO = new UserDTO();
        senderDTO.setId(1);

        UserDTO receiverDTO = new UserDTO();
        receiverDTO.setId(2);

        when(userRepository.findById(1)).thenReturn(Optional.of(sender));
        when(userRepository.findById(2)).thenReturn(Optional.of(receiver));
        when(friendRequestRepository.findBetweenUsers(sender, receiver)).thenReturn(null);
        when(friendListRepository.existsByUserAndFriend(any(), any())).thenReturn(false);
        when(friendRequestRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        FriendRequestDTO result = friendRequestService.sendFriendRequest(senderDTO.getId(), receiverDTO.getId());

        assertNotNull(result);
        assertEquals(FriendRequestStatus.PENDING, result.getFriendRequestStatus());
    }

    @Test
    void testSendFriendRequest_AlreadyFriends_ThrowsException() {
        User sender = new User();
        sender.setId(1);

        User receiver = new User();
        receiver.setId(2);

        UserDTO senderDTO = new UserDTO();
        senderDTO.setId(1);

        UserDTO receiverDTO = new UserDTO();
        receiverDTO.setId(2);

        when(userRepository.findById(1)).thenReturn(Optional.of(sender));
        when(userRepository.findById(2)).thenReturn(Optional.of(receiver));
        when(friendListRepository.existsByUserAndFriend(any(), any())).thenReturn(true);

        assertThrows(AlreadyExisitsException.class, () -> {
            friendRequestService.sendFriendRequest(senderDTO.getId(), receiverDTO.getId());
        });
    }

    @Test
    void testCancelFriendRequest_Success() {
        // Dummy User-Objekte
        User sender = new User();
        sender.setId(1);

        User receiver = new User();
        receiver.setId(2);

        // FriendRequest vorbereiten
        FriendRequest request = new FriendRequest();
        request.setId(123);
        request.setSender(sender); 
        request.setReceiver(receiver); 
        request.setFriendRequestStatus(FriendRequestStatus.PENDING);

        // DTO vorbereiten
        FriendRequestDTO dto = new FriendRequestDTO();
        dto.setId(123);

        when(friendRequestRepository.findById(123)).thenReturn(Optional.of(request));

        FriendRequestDTO result = friendRequestService.cancelFriendRequest(dto);

        assertEquals(FriendRequestStatus.DECLIEND, result.getFriendRequestStatus());
        verify(friendListRepository).deleteById(123);
    }


    @Test
    void testAcceptFriendRequest_Success() {
        int senderId = 1;
        int receiverId = 2;

        User sender = new User();
        sender.setId(senderId);

        User receiver = new User();
        receiver.setId(receiverId);

        FriendRequestDTO dto = new FriendRequestDTO();
        dto.setId(10);
        dto.setSenderId(senderId);
        dto.setReceiverId(receiverId);

        FriendRequest entity = new FriendRequest();
        entity.setId(10);
        entity.setFriendRequestStatus(FriendRequestStatus.PENDING);

        when(userRepository.findById(senderId)).thenReturn(Optional.of(sender));
        when(userRepository.findById(receiverId)).thenReturn(Optional.of(receiver));
        when(friendRequestRepository.findBetweenUsers(sender, receiver)).thenReturn(null);
        when(friendListRepository.existsByUserAndFriend(any(), any())).thenReturn(false);
        when(friendRequestRepository.save(any())).thenReturn(entity);

        FriendRequestDTO result = friendRequestService.acceptFriendRequest(dto);

        assertEquals(FriendRequestStatus.ACCEPTED, result.getFriendRequestStatus());
        verify(friendListService).addUserToFriendListFromId(eq(senderId), any());
    }

   

}

