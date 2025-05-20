package de.fhms.sweng.contactlist.outbound;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import de.fhms.sweng.contactlist.model.FriendList;
import de.fhms.sweng.contactlist.model.User;

@Repository
public interface FriendListRepository extends JpaRepository<FriendList, Integer> {

    @Query("""
        SELECT CASE WHEN COUNT(f) > 0 THEN true ELSE false END
        FROM FriendList f
        WHERE f.user = :owner AND :friend MEMBER OF f.friendList
    """)
    boolean existsByUserAndFriend(@Param("owner") User owner, @Param("friend") User friend);

}
