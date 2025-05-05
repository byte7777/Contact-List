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
    
    
    boolean existsById(Long id);
    void deleteById(Long id);
    List<User> findAllByFirstName(String name);
    List<User> findAllByLastName(String name);
    List<User> findAllByAge(Integer age);
    List<User> findAllByBirthday(String brithday);
    List<User> findAllByNumber(String number);
    List<User> findAllByEmail(String email);
    User findByEmail(String email);
    User findBynotes(String notes);

}
