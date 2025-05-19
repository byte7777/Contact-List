package de.fhms.sweng.contactlist.outbound;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import de.fhms.sweng.contactlist.model.FriendList;
import de.fhms.sweng.contactlist.model.User;

@Repository
public interface FriendListRepository extends JpaRepository<FriendList, Integer> {

    //for FriendRequest
    boolean existsByOwnerAndFriend(User owner, User friend);

}
