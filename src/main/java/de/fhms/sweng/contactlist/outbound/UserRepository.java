package de.fhms.sweng.contactlist.outbound;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import de.fhms.sweng.contactlist.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, Integer>, CustomUserRepository {
    
    //basic functions

    //müsste noch die rückgabe anpasen 
    boolean existsById(Long id);
    void deleteById(Long id);
    User findByfirstname(String name);
    User findBylastname(String name);
    User findByage(Integer age);
    User findBybirthday(String brithday);
    User findBynumber(String number);
    User findByemail(String email);
    User findBynotes(String notes);
    
    //
    //Custom querrys
    //


        //
        //Updates 4 db
        //

    //update firstname
    @Transactional
    @Modifying
    @Query("UPDATE User u SET u.firstName = :newFirstName WHERE u.id = :id")
    int updateFirstNameById(@Param("id") int id, @Param("newFirstName") String newFirstName);

    //update lastname
    @Transactional
    @Modifying
    @Query("UPDATE User u SET u.lastName = :newLastName WHERE u.id = :id")
    int updateLastNameById(@Param("id") int id, @Param("newLastName") String newLastName);

    //update frist and secend name
    @Transactional
    @Modifying
    @Query("UPDATE User u SET u.firstName = :newFirstName, u.lastName = :newLastName WHERE u.id = :id")
    int updateFirstAndLastNameById(@Param("id") int id, @Param("newFirstName") String newFirstName, @Param("newLastName") String newLastName);

    //update age
    @Transactional
    @Modifying
    @Query("UPDATE User u SET u.age = :newAge WHERE u.id = :id")
    int updateAgeById(@Param("id") int id, @Param("newAge") int newAge);

       //update brithday
       @Transactional
       @Modifying
       @Query("UPDATE User u SET u.birthday = :newBirthday WHERE u.id = :id")
       int updateBirthdayById(@Param("id") int id, @Param("newBirthday") String birthday);

         //update number
         @Transactional
         @Modifying
         @Query("UPDATE User u SET u.number = :newNumber WHERE u.id = :id")
         int updateNumberById(@Param("id") int id, @Param("newNumber") String newNumber);

        //update email
       @Transactional
       @Modifying
       @Query("UPDATE User u SET u.email = :newEmail WHERE u.id = :id")
       int updateEmailById(@Param("id") int id, @Param("newEmail") String newEmail);


}
