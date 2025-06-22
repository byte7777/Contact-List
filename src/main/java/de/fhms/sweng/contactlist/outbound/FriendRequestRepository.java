package de.fhms.sweng.contactlist.outbound;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import de.fhms.sweng.contactlist.model.FriendRequest;
import de.fhms.sweng.contactlist.model.FriendRequestStatus;
import de.fhms.sweng.contactlist.model.User;

/**
 * Repository interface for accessing and managing {@link FriendRequest} entities in the database.
 * Provides methods to find friend requests between users, check existence, and filter by status.
 */
public interface FriendRequestRepository extends JpaRepository<FriendRequest, Integer> {

    /**
     * Finds a friend request by its ID.
     * @param friendRequest the FriendRequest entity to search for
     * @return the found FriendRequest, or null if not found
     */
    FriendRequest findById(FriendRequest friendRequest);

    /**
     * Checks if a friend request exists between the given sender and receiver.
     * @param sender the sender FriendRequest entity
     * @param receiver the receiver FriendRequest entity
     * @return true if a friend request exists, false otherwise
     */
    boolean existsBySenderAndReceiver(FriendRequest sender, FriendRequest receiver);

    /**
     * Finds a friend request between two users, regardless of direction.
     * @param user1 the first user
     * @param user2 the second user
     * @return the FriendRequest between the users, or null if not found
     */
    @Query("""
    SELECT fr FROM FriendRequest fr 
    WHERE (fr.sender = :user1 AND fr.receiver = :user2)
       OR (fr.sender = :user2 AND fr.receiver = :user1) """)
    FriendRequest findBetweenUsers(@Param("user1") User user1, @Param("user2") User user2);

    /**
     * Finds all friend requests received by a user with a specific status.
     * @param receiverId the ID of the receiver
     * @param status the status of the friend request
     * @return a list of FriendRequest entities
     */
    List<FriendRequest> findAllByReceiverIdAndFriendRequestStatus(int receiverId, FriendRequestStatus status);

}