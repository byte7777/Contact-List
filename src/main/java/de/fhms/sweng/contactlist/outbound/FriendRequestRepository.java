package de.fhms.sweng.contactlist.outbound;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import de.fhms.sweng.contactlist.model.FriendRequest;
import de.fhms.sweng.contactlist.model.FriendRequestStatus;
import de.fhms.sweng.contactlist.model.User;

public interface FriendRequestRepository extends JpaRepository<FriendRequest, Integer> {

    FriendRequest findById(FriendRequest friendRequest);
    boolean existsBySenderAndReceiver(FriendRequest sender, FriendRequest receiver);

    @Query("""
    SELECT fr FROM FriendRequest fr 
    WHERE (fr.sender = :user1 AND fr.receiver = :user2)
       OR (fr.sender = :user2 AND fr.receiver = :user1) """)
    FriendRequest findBetweenUsers(@Param("user1") User user1, @Param("user2") User user2);

    List<FriendRequest> findAllByReceiverIdAndFriendRequestStatus(int receiverId, FriendRequestStatus status);


    
}
