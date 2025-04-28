package de.fhms.sweng.contactlist.outbound;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import de.fhms.sweng.contactlist.model.FriendList;

@Repository
public interface friendListRepository extends JpaRepository<FriendList, Integer> {


}
