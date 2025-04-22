package de.fhms.sweng.contactlist.outbound;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import de.fhms.sweng.contactlist.model.User;

public interface UserRepository extends JpaRepository<User, Integer> {
    
    //basic functions
    User findById(Long id);
    boolean existsById(Long id);
    void deleteById(Long id);
    User findByfirstname(String name);
    User findBylastname(String name);
    User findByage(Integer age);
    User findBybirthday(String brithday);
    User findBynumber(String number);
    User findByemail(String email);
    User findBynotes(String notes);
   

    //custom qurreys

      //UPDATES 4 DB
        /* 
      @Modifying
      @Query("UPDATE User u SET u.firstname = :firstname WHERE u.id = :id")
      int updateFirstnameById(@Param("id") Long id, @Param("firstname") String firstname);
      */

}
