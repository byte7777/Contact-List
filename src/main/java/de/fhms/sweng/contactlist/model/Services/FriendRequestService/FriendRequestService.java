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
import de.fhms.sweng.contactlist.model.Services.FriendListService.ManageFriendListService;
import de.fhms.sweng.contactlist.outbound.FriendRequestRepository;
import de.fhms.sweng.contactlist.outbound.UserRepository;
import de.fhms.sweng.contactlist.outbound.friendListRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class FriendRequestService {

    private static final Logger LOGGER = LoggerFactory.getLogger(FriendRequestService.class);

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private FriendRequestRepository friendRequestRepository;
    @Autowired
    private friendListRepository friendListRepository;
    @Autowired
    private ManageFriendListService friendListService;

    /**
     * Sends a friend request from one user to another.
     *
     * @param senderDTO The UserDTO of the sender.
     * @param revciverDTO The UserDTO of the receiver.
     * @return The FriendRequestDTO representing the created friend request.
     * @throws NotFoundException If the sender or receiver is not found in the database.
     * @throws IllegalArgumentException If the sender and receiver are the same user.
     * @throws AlreadyExisits If a friend request already exists or the users are already friends.
     */
    public FriendRequestDTO sendFriendRequest(UserDTO senderDTO, UserDTO revciverDTO) {
        LOGGER.trace("Started sendFriendRequest method");
        LOGGER.info("Attempting to send a friend request from user ID {} to user ID {}", senderDTO.getId(), revciverDTO.getId());

        User sender = userRepository.findById(senderDTO.getId())
            .orElseThrow(() -> new NotFoundException("Sender not found"));
        LOGGER.debug("Sender with ID {} found in the database", senderDTO.getId());

        User receiver = userRepository.findById(revciverDTO.getId())
            .orElseThrow(() -> new NotFoundException("Receiver not found"));
        LOGGER.debug("Receiver with ID {} found in the database", revciverDTO.getId());

        if (sender.equals(receiver)) {
            LOGGER.warn("Sender and receiver are the same user");
            throw new IllegalArgumentException("Sender and Receiver cannot be the same User");
        }

        checkIfFriendshipExists(sender, receiver);

        FriendRequest newRequest = new FriendRequest();
        newRequest.setSender(sender);
        newRequest.setReceiver(receiver);
        newRequest.setFriendRequestStatus(FriendRequestStatus.PENDING);

        friendRequestRepository.save(newRequest);
        LOGGER.info("Friend request successfully created from user ID {} to user ID {}", senderDTO.getId(), revciverDTO.getId());
        return createDTO(newRequest);
    }

    /**
     * Cancels a friend request.
     *
     * @param friendRequestDTO The FriendRequestDTO representing the friend request to cancel.
     * @return The updated FriendRequestDTO with the status set to DECLINED.
     * @throws NotFoundException If the friend request is not found in the database.
     */
    public FriendRequestDTO cancelFriendRequest(FriendRequestDTO friendRequestDTO) {
        LOGGER.trace("Started cancelFriendRequest method for friend request ID {}", friendRequestDTO.getId());
        FriendRequest friendRequest = friendRequestRepository.findById(friendRequestDTO.getId())
            .orElseThrow(() -> new NotFoundException("Friend request was not found"));

        friendListRepository.deleteById(friendRequest.getId());
        LOGGER.info("Friend request with ID {} has been deleted", friendRequest.getId());

        friendRequest.setFriendRequestStatus(FriendRequestStatus.DECLIEND);
        LOGGER.info("Friend request with ID {} has been marked as DECLINED", friendRequest.getId());
        return createDTO(friendRequest);
    }

    /**
     * Accepts a friend request and adds the sender to the receiver's friend list.
     *
     * @param friendRequestDTO The FriendRequestDTO representing the friend request to accept.
     * @return The updated FriendRequestDTO with the status set to ACCEPTED.
     * @throws NotFoundException If the sender, receiver, or friend request is not found in the database.
     */
    public FriendRequestDTO acceptFriendRequest(FriendRequestDTO friendRequestDTO) {
        LOGGER.trace("Started acceptFriendRequest method for friend request ID {}", friendRequestDTO.getId());
        User sender = userRepository.findById(friendRequestDTO.getSenderId())
            .orElseThrow(() -> new NotFoundException("Sender was not found"));
        LOGGER.debug("Sender with ID {} found in the database", friendRequestDTO.getSenderId());

        User receiver = userRepository.findById(friendRequestDTO.getReceiverId())
            .orElseThrow(() -> new NotFoundException("Receiver was not found"));
        LOGGER.debug("Receiver with ID {} found in the database", friendRequestDTO.getReceiverId());

        checkIfFriendshipExists(sender, receiver);

        FriendRequest friendRequestEntity = createEntity(friendRequestDTO, sender, receiver);

        User newFriend = userRepository.findById(friendRequestDTO.getReceiverId())
            .orElseThrow(() -> new NotFoundException("User was not found"));
        LOGGER.debug("New friend with ID {} found in the database", friendRequestDTO.getReceiverId());

        UserDTO tmp = createUserDTO(newFriend);

        friendListService.addUserToFriendListFromId(friendRequestDTO.getSenderId(), tmp);
        LOGGER.info("User with ID {} added to the friend list of user ID {}", friendRequestDTO.getReceiverId(), friendRequestDTO.getSenderId());

        friendRequestEntity.setFriendRequestStatus(FriendRequestStatus.ACCEPTED);
        friendRequestRepository.save(friendRequestEntity);
        LOGGER.info("Friend request with ID {} has been marked as ACCEPTED", friendRequestDTO.getId());
        return createDTO(friendRequestEntity);
    }

    /**
     * Checks if a friendship or friend request already exists between two users.
     *
     * @param sender The sender user.
     * @param receiver The receiver user.
     * @throws AlreadyExisits If a friend request or friendship already exists between the users.
     */
    private void checkIfFriendshipExists(User sender, User receiver) {
        LOGGER.trace("Started checkIfFriendshipExists method for sender ID {} and receiver ID {}", sender.getId(), receiver.getId());

        FriendRequest existingRequest = friendRequestRepository.findBetweenUsers(sender, receiver);
        if (existingRequest != null) {
            LOGGER.warn("A friend request already exists between user ID {} and user ID {}", sender.getId(), receiver.getId());
            throw new AlreadyExisits("A friend request already exists between these users.");
        }

        boolean alreadyFriends = friendListRepository.existsByOwnerAndFriend(sender, receiver)
            || friendListRepository.existsByOwnerAndFriend(receiver, sender);
        if (alreadyFriends) {
            LOGGER.warn("Users with ID {} and ID {} are already friends", sender.getId(), receiver.getId());
            throw new AlreadyExisits("These users are already friends.");
        }

        LOGGER.info("No existing friendship or friend request found between user ID {} and user ID {}", sender.getId(), receiver.getId());
    }

    /**
     * Maps a FriendRequest entity to a FriendRequestDTO.
     *
     * @param entity The FriendRequest entity to map.
     * @return The mapped FriendRequestDTO.
     */
    private FriendRequestDTO createDTO(FriendRequest entity) {
        LOGGER.debug("Mapping FriendRequest entity to FriendRequestDTO");
        FriendRequestDTO dto = new FriendRequestDTO();
        dto.setId(entity.getId());
        dto.setSenderId(entity.getSender().getId());
        dto.setReceiverId(entity.getReceiver().getId());
        dto.setFriendRequestStatus(entity.getFriendRequestStatus());
        return dto;
    }

    /**
     * Maps a FriendRequestDTO to a FriendRequest entity.
     *
     * @param dto The FriendRequestDTO to map.
     * @param sender The sender user.
     * @param receiver The receiver user.
     * @return The mapped FriendRequest entity.
     */
    private FriendRequest createEntity(FriendRequestDTO dto, User sender, User receiver) {
        LOGGER.debug("Mapping FriendRequestDTO to FriendRequest entity");
        FriendRequest entity = new FriendRequest();
        entity.setId(dto.getId());
        entity.setSender(sender);
        entity.setReceiver(receiver);
        entity.setFriendRequestStatus(dto.getFriendRequestStatus());
        return entity;
    }

    /**
     * Maps a User entity to a UserDTO.
     *
     * @param userEnitiy The User entity to map.
     * @return The mapped UserDTO.
     */
    private UserDTO createUserDTO(User userEnitiy) {
        LOGGER.debug("Mapping User entity to UserDTO");
        return new UserDTO()
            .setId(userEnitiy.getId())
            .setFirstname(userEnitiy.getFirstname())
            .setLastname(userEnitiy.getLastname())
            .setAge(userEnitiy.getAge())
            .setBirthday(userEnitiy.getBirthday())
            .setNumber(userEnitiy.getNumber())
            .setPassword(userEnitiy.getPassword())
            .setEmail(userEnitiy.getEmail())
            .setNotes(userEnitiy.getNotes());
    }
}
