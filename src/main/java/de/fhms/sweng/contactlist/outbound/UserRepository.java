package de.fhms.sweng.contactlist.outbound;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import de.fhms.sweng.contactlist.model.User;

/**
 * Repository interface for accessing and managing {@link User} entities in the database.
 * Provides methods for finding, checking existence, and deleting users by various attributes.
 */
@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

    /**
     * Checks if a user exists by their ID.
     * @param id the user ID
     * @return true if a user with the given ID exists, false otherwise
     */
    boolean existsById(Long id);

    /**
     * Deletes a user by their ID.
     * @param id the user ID
     */
    void deleteById(Long id);

    /**
     * Deletes a user by their email address.
     * @param email the user's email address
     */
    void deleteByEmail(String email);

    /**
     * Finds all users with the given first name.
     * @param name the first name to search for
     * @return a list of users with the given first name
     */
    List<User> findAllByFirstname(String name);

    /**
     * Finds all users with the given last name.
     * @param name the last name to search for
     * @return a list of users with the given last name
     */
    List<User> findAllByLastname(String name);

    /**
     * Finds all users with the given age.
     * @param age the age to search for
     * @return a list of users with the given age
     */
    List<User> findAllByAge(int age);

    /**
     * Finds all users with the given birthday.
     * @param brithday the birthday string (format: dd.MM.yyyy)
     * @return a list of users with the given birthday
     */
    List<User> findAllByBirthday(String brithday);

    /**
     * Finds all users with the given phone number.
     * @param number the phone number to search for
     * @return a list of users with the given phone number
     */
    List<User> findAllByNumber(String number);

    /**
     * Finds all users with the given email address.
     * @param email the email address to search for
     * @return a list of users with the given email address
     */
    List<User> findAllByEmail(String email);

    /**
     * Finds a user by their email address.
     * @param email the email address to search for
     * @return the user with the given email address, or null if not found
     */
    User findByEmail(String email);

    /**
     * Finds a user by their notes.
     * @param notes the notes to search for
     * @return the user with the given notes, or null if not found
     */
    User findBynotes(String notes);

    /**
     * Checks if a user exists by their email address.
     * @param email the email address to check
     * @return true if a user with the given email exists, false otherwise
     */
    boolean existsByEmail(String email);

}