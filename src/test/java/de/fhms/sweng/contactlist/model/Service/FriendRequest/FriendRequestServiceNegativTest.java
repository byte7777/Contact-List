package de.fhms.sweng.contactlist.model.Service.FriendRequest;



import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import de.fhms.sweng.contactlist.inbound.dto.FriendRequestDTO;
import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.Exception.AlreadyExisitsException;
import de.fhms.sweng.contactlist.model.Exception.NotFoundException;
import de.fhms.sweng.contactlist.model.FriendRequest;
import de.fhms.sweng.contactlist.model.FriendRequestStatus;
import de.fhms.sweng.contactlist.model.Services.FriendListService.ManageFriendListService;
import de.fhms.sweng.contactlist.model.Services.FriendRequestService.FriendRequestService;
import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.outbound.FriendListRepository;
import de.fhms.sweng.contactlist.outbound.FriendRequestRepository;
import de.fhms.sweng.contactlist.outbound.UserRepository;

@Disabled
@ExtendWith(MockitoExtension.class)
class FriendRequestServiceNegativTest {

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

    // ========== sendFriendRequest ==========

    @Test
    void testSendFriendRequest_Success() {
        User sender = createUser(1);
        User receiver = createUser(2);
        UserDTO senderDTO = createUserDTO(1);
        UserDTO receiverDTO = createUserDTO(2);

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
    void testSendFriendRequest_SameUser_ThrowsException() {
        User user = createUser(1);
        UserDTO dto = createUserDTO(1);

        when(userRepository.findById(1)).thenReturn(Optional.of(user));

        assertThrows(IllegalArgumentException.class, () ->
            friendRequestService.sendFriendRequest(user.getId(), dto.getId())
        );
    }

    @Test
    void testSendFriendRequest_SenderNotFound() {
        UserDTO senderDTO = createUserDTO(1);
        UserDTO receiverDTO = createUserDTO(2);

        when(userRepository.findById(1)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () ->
            friendRequestService.sendFriendRequest(senderDTO.getId(), receiverDTO.getId())
        );
    }

    @Test
    void testSendFriendRequest_ReceiverNotFound() {
        User sender = createUser(1);
        UserDTO senderDTO = createUserDTO(1);
        UserDTO receiverDTO = createUserDTO(2);

        when(userRepository.findById(1)).thenReturn(Optional.of(sender));
        when(userRepository.findById(2)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () ->
            friendRequestService.sendFriendRequest(senderDTO.getId(), receiverDTO.getId())
        );
    }

    @Test
    void testSendFriendRequest_AlreadyFriends() {
        User sender = createUser(1);
        User receiver = createUser(2);
        UserDTO senderDTO = createUserDTO(1);
        UserDTO receiverDTO = createUserDTO(2);

        when(userRepository.findById(1)).thenReturn(Optional.of(sender));
        when(userRepository.findById(2)).thenReturn(Optional.of(receiver));
        when(friendListRepository.existsByUserAndFriend(any(), any())).thenReturn(true);

        assertThrows(AlreadyExisitsException.class, () ->
            friendRequestService.sendFriendRequest(sender.getId(), receiver.getId())
        );
    }

    // ========== cancelFriendRequest ==========

    @Test
    void testCancelFriendRequest_Success() {
        User sender = createUser(1);
        User receiver = createUser(2);
        FriendRequest request = new FriendRequest();
        request.setId(123);
        request.setSender(sender);
        request.setReceiver(receiver);
        request.setFriendRequestStatus(FriendRequestStatus.PENDING);

        FriendRequestDTO dto = new FriendRequestDTO();
        dto.setId(123);

        when(friendRequestRepository.findById(123)).thenReturn(Optional.of(request));

        FriendRequestDTO result = friendRequestService.cancelFriendRequest(dto);

        assertEquals(FriendRequestStatus.DECLIEND, result.getFriendRequestStatus());
        verify(friendListRepository).deleteById(123);
    }

    @Test
    void testCancelFriendRequest_NotFound() {
        FriendRequestDTO dto = new FriendRequestDTO();
        dto.setId(123);

        when(friendRequestRepository.findById(123)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () ->
            friendRequestService.cancelFriendRequest(dto)
        );
    }

    // ========== acceptFriendRequest ==========

    @Test
    void testAcceptFriendRequest_Success() {
        int senderId = 1;
        int receiverId = 2;

        User sender = createUser(senderId);
        User receiver = createUser(receiverId);

        FriendRequestDTO dto = new FriendRequestDTO();
        dto.setId(10);
        dto.setSenderId(senderId);
        dto.setReceiverId(receiverId);

        when(userRepository.findById(senderId)).thenReturn(Optional.of(sender));
        when(userRepository.findById(receiverId)).thenReturn(Optional.of(receiver));
       // when(friendRequestRepository.findBetweenUsers(sender, receiver)).thenReturn(null);
        when(friendListRepository.existsByUserAndFriend(any(), any())).thenReturn(false);

        FriendRequestDTO result = friendRequestService.acceptFriendRequest(dto);

        assertEquals(FriendRequestStatus.ACCEPTED, result.getFriendRequestStatus());
        verify(friendListService).addUserToFriendListFromId(eq(senderId), any());
        verify(friendRequestRepository).save(any());
    }

    @Test
    void testAcceptFriendRequest_SenderNotFound() {
        FriendRequestDTO dto = new FriendRequestDTO();
        dto.setSenderId(1);
        dto.setReceiverId(2);

        when(userRepository.findById(1)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () ->
            friendRequestService.acceptFriendRequest(dto)
        );
    }

    @Test
    void testAcceptFriendRequest_ReceiverNotFound() {
        FriendRequestDTO dto = new FriendRequestDTO();
        dto.setSenderId(1);
        dto.setReceiverId(2);

        when(userRepository.findById(1)).thenReturn(Optional.of(createUser(1)));
        when(userRepository.findById(2)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () ->
            friendRequestService.acceptFriendRequest(dto)
        );
    }

    // ========== Helper-Methoden ==========

    private User createUser(int id) {
        User user = new User();
        user.setId(id);
        return user;
    }

    private UserDTO createUserDTO(int id) {
        UserDTO dto = new UserDTO();
        dto.setId(id);
        return dto;
    }
}
