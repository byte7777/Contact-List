package de.fhms.sweng.contactlist.outbound;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import de.fhms.sweng.contactlist.model.FriendList;
import de.fhms.sweng.contactlist.model.User;

/**
 * Repository interface for accessing and managing {@link FriendList} entities in the database.
 * Provides methods to check if a friendship exists between two users.
 */
@Repository
public interface FriendListRepository extends JpaRepository<FriendList, Integer> {

    /**
     * Checks if a friendship exists between the given owner and friend.
     *
     * @param owner  the user who owns the friend list
     * @param friend the user to check for friendship
     * @return true if the friend is in the owner's friend list, false otherwise
     */
    @Query("""
        SELECT CASE WHEN COUNT(f) > 0 THEN true ELSE false END
        FROM FriendList f
        WHERE f.user = :owner AND :friend MEMBER OF f.friendList
    """)
    boolean existsByUserAndFriend(@Param("owner") User owner, @Param("friend") User friend);

}