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
    List<User> findUserByFirstNameOrLastNameOrBirthday(String email);
    
    //
    //Custom querrys
    //


        //
        //Updates 4 db
        //

    //update firstname
    @Transactional
    @Modifying
    @Query("UPDATE User u SET u.firstName = :firstName WHERE u.id = :id")
    int updateFirstNameById(@Param("id") int id, @Param("firstName") String firstName);
    

    //update lastname
    @Transactional
    @Modifying
    @Query("UPDATE User u SET u.lastName = :lastName WHERE u.id = :id")
    int updateLastNameById(@Param("id") int id, @Param("lastName") String lastName);

// update first and last name
@Transactional
@Modifying
@Query("UPDATE User u SET u.firstName = :firstName, u.lastName = :lastName WHERE u.id = :id")
int updateFirstAndLastNameById(@Param("id") int id, @Param("firstName") String firstName, @Param("lastName") String lastName);

// update age
@Transactional
@Modifying
@Query("UPDATE User u SET u.age = :age WHERE u.id = :id")
int updateAgeById(@Param("id") int id, @Param("age") int age);

// update birthday
@Transactional
@Modifying
@Query("UPDATE User u SET u.birthday = :birthday WHERE u.id = :id")
int updateBirthdayById(@Param("id") int id, @Param("birthday") String birthday);

// update number
@Transactional
@Modifying
@Query("UPDATE User u SET u.number = :number WHERE u.id = :id")
int updateNumberById(@Param("id") int id, @Param("number") String number);

// update email
@Transactional
@Modifying
@Query("UPDATE User u SET u.email = :email WHERE u.id = :id")
int updateEmailById(@Param("id") int id, @Param("email") String email);

// update notes
@Transactional
@Modifying
@Query("UPDATE User u SET u.notes = :notes WHERE u.id = :id")
int updateNotesById(@Param("id") int id, @Param("notes") String notes);



}
