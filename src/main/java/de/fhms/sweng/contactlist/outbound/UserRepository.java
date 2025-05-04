package de.fhms.sweng.contactlist.outbound;

import java.util.List;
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


}
