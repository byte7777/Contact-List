package de.fhms.sweng.contactlist.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import jakarta.annotation.Generated;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

/**
 * Entity representing a user in the system.
 * Contains personal information, authentication data, and relationships to addresses, friend lists, and friend requests.
 * Provides validation for fields and utility methods for user management.
 */
@Entity
@Table(name = "users")
public class User {

    /**
     * The user's friend list (one-to-one relationship).
     */
    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
    private FriendList friendList;

    /**
     * The user's address (one-to-one relationship).
     */
    @OneToOne(cascade = CascadeType.ALL)
    private Address address;

    /**
     * Friend requests sent by this user (one-to-many relationship).
     */
    @OneToMany(mappedBy = "sender", cascade = CascadeType.ALL)
    private List<FriendRequest> friendReqeustSender;

    /**
     * Friend requests received by this user (one-to-many relationship).
     */
    @OneToMany(mappedBy = "receiver", cascade = CascadeType.ALL)
    private List<FriendRequest> friendReqeustRecv;

    // Primitive attributes

    /**
     * Unique identifier for the user.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    /**
     * The user's first name.
     */
    private String firstname;

    /**
     * The user's last name.
     */
    private String lastname;

    /**
     * The user's age.
     */
    private int age;

    /**
     * The user's birthday as a string (format: dd.MM.yyyy).
     */
    private String birthday;

    /**
     * The user's phone number.
     */
    private String number;

    /**
     * The user's email address.
     */
    private String email;

    /**
     * The user's password (hashed).
     */
    private String password;

    /**
     * Additional notes about the user.
     */
    @Lob
    private String notes;

    /**
     * The user's role (e.g., USER, ADMIN).
     */
    @Enumerated(EnumType.STRING)
    private Role role = Role.USER;

    /**
     * Indicates if the user is a premium user.
     */
    private boolean isPremiumUser = false;

    /**
     * The date until which the user has premium status.
     */
    private LocalDate premiumUntil = null;

    /**
     * Counter for the number of messages sent by the user.
     */
    private int messageCounter = 0;

    /**
     * Default constructor.
     */
    public User() {}

    /**
     * Constructs a user with basic information.
     * @param firstname the user's first name
     * @param lastname the user's last name
     * @param age the user's age
     * @param email the user's email address
     * @throws IllegalArgumentException if the email is invalid
     */
    public User(String firstname, String lastname, int age, String email) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.age = age;
        if (!isValidEmail(email)) {
            throw new IllegalArgumentException("Invalid E-Mail-Adresse: " + email);
        }
        this.email = email;
    }

    // Getters and setters

    /**
     * Gets the user's unique identifier.
     * @return the user ID
     */
    public int getId() {
        return id;
    }

    /**
     * Sets the user's unique identifier.
     * @param id the user ID
     * @return this User instance
     */
    public User setId(int id) {
        this.id = id;
        return this;
    }

    /**
     * Gets the user's first name.
     * @return the first name
     */
    public String getFirstname() {
        return firstname;
    }

    /**
     * Sets the user's first name.
     * @param firstname the first name
     * @return this User instance
     */
    public User setFirstname(String firstname) {
        this.firstname = firstname;
        return this;
    }

    /**
     * Gets the user's last name.
     * @return the last name
     */
    public String getLastname() {
        return lastname;
    }

    /**
     * Sets the user's last name.
     * @param lastname the last name
     * @return this User instance
     */
    public User setLastname(String lastname) {
        this.lastname = lastname;
        return this;
    }

    /**
     * Gets the user's age.
     * @return the age
     */
    public int getAge() {
        return age;
    }

    /**
     * Sets the user's age.
     * @param age the age to set
     * @return this User instance
     * @throws IllegalArgumentException if the age is negative or not valid
     */
    public User setAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Illegal age: " + age);
        }
        if (!isValidAge(age)) {
            throw new IllegalArgumentException("Illegal age: " + age);
        }
        this.age = age;
        return this;
    }

    /**
     * Gets the user's birthday.
     * @return the birthday string
     */
    public String getBirthday() {
        return birthday;
    }

    /**
     * Sets the user's birthday.
     * @param birthday the birthday string (format: dd.MM.yyyy)
     * @return this User instance
     * @throws IllegalArgumentException if the birthday is not valid
     */
    public User setBirthday(String birthday) {
        if (birthday == null) {
            return this;
        } // its allowed to have a null birthday

        if (!isValidBirthday(birthday)) {
            throw new IllegalArgumentException("Illegal birthday: " + birthday);
        }
        this.birthday = birthday;
        return this;
    }

    /**
     * Gets the user's phone number.
     * @return the phone number
     */
    public String getNumber() {
        return number;
    }

    /**
     * Sets the user's phone number.
     * @param number the phone number
     * @return this User instance
     * @throws IllegalArgumentException if the number is not valid
     */
    public User setNumber(String number) {
        if (number == null)  {
            this.number = number;
            return this; 
        } // its allowed to have a null number

        if (!isValidNumber(number)) {
            throw new IllegalArgumentException("Illegal Handynummer: " + number);
        }
        this.number = number;
        return this;
    }

    /**
     * Gets the user's email address.
     * @return the email address
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the user's email address.
     * @param email the email address
     * @return this User instance
     * @throws IllegalArgumentException if the email is not valid
     */
    public User setEmail(String email) {
        if (email == null) return this; // its allowed to have a null number
        if (!isValidEmail(email)) {
            throw new IllegalArgumentException("Illegal E-Mail: " + email);
        }
        this.email = email;
        return this;
    }

    /**
     * Gets the user's notes.
     * @return the notes
     */
    public String getNotes() {
        return notes;
    }

    /**
     * Sets the user's notes.
     * @param notes the notes to set
     * @return this User instance
     */
    public User setNotes(String notes) {
        this.notes = notes;
        return this;
    }

    /**
     * Gets the user's address.
     * @return the address
     */
    public Address getAddress() {
        return address;
    }

    /**
     * Sets the user's address.
     * @param address the address to set
     * @return this User instance
     */
    public User setAddress(Address address) {
        this.address = address;
        return this;
    }

    /**
     * Gets the user's friend list.
     * @return the FriendList
     */
    public FriendList getFriendList() {
        if (friendList == null) {
            friendList = new FriendList();
        }
        return friendList;
    }

    /**
     * Sets the user's friend list.
     * @param friendList the FriendList to set
     * @return this User instance
     */
    public User setFriendList(FriendList friendList) {
        this.friendList = friendList;
        return this;
    } 

    /**
     * Sets the user's password.
     * @param password the password to set
     * @return this User instance
     */
    public User setPassword(String password){
        this.password = password;
        return this; 
    }

    /**
     * Gets the user's password.
     * @return the password
     */
    public String getPassword() {
        return password; 
    }

    /**
     * Gets the user's role.
     * @return the role
     */
    public Role getRole() {
        return role;
    }

    /**
     * Sets the user's role.
     * @param role the role to set
     * @return this User instance
     */
    public User setRole(Role role) {
        this.role = role;
        return this;
    }

    /**
     * Gets the hashed version of the user's password.
     * @return the hashed password
     */
    public String getPasswordHash() {
        PasswordEncoder encoder = new BCryptPasswordEncoder();
        return encoder.encode(password);
    }

    /**
     * Sets the date until which the user has premium status.
     * @param preiumUntil the premium expiration date
     * @return this User instance
     */
    public User setPremiumUntil(LocalDate preiumUntil) {
        this.premiumUntil = preiumUntil;
        return this;
    }

    /**
     * Gets the user's message counter.
     * @return the message counter
     */
    public int getMessageCounter() {
        return messageCounter;
    }

    /**
     * Sets the user's message counter.
     * @param messageCounte the message counter value
     */
    public void setMessageCounter(int messageCounte) {
        this.messageCounter = messageCounte;
    }

    /**
     * Gets the date until which the user has premium status.
     * @return the premium expiration date
     */
    public LocalDate getPremiumUntil() {
        return premiumUntil;
    }

    /**
     * Checks if the user is a premium user.
     * @return true if the user is premium, false otherwise
     */
    public boolean isPremiumUser() {
        return isPremiumUser;
    }

    /**
     * Sets the premium user status.
     * @param isPremiumUser true if the user is premium, false otherwise
     * @return this User instance
     */
    public User setPremiumUser(boolean isPremiumUser) {
        this.isPremiumUser = isPremiumUser;
        return this;
    }

    /**
     * Returns a string representation of the user.
     * @return a string with user details
     */
    @Generated("jacoco-exclude")
    @Override
    public String toString() {
        return "User [id=" + id + ", firstname=" + firstname + ", lastname=" + lastname + ", age=" + age + ", birthday="
                + birthday + ", number=" + number + ", email=" + email + ", password=" + password + ", notes=" + notes
                + "]";
    }

    /**
     * Checks if this user is equal to another object based on the user ID.
     * @param o the object to compare
     * @return true if the objects are equal, false otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return id == user.id;
    }

    /**
     * Returns the hash code for this user based on the user ID.
     * @return the hash code
     */
    @Generated("jacoco-exclude")
    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    /**
     * Validates the format of an email address.
     * @param email the email address to validate
     * @return true if the email is valid, false otherwise
     */
    private boolean isValidEmail(String email) {
        String emailRegex = "^[\\wäöüÄÖÜß.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$";
        return email.matches(emailRegex);
    }

    /**
     * Validates the format of a phone number.
     * @param number the phone number to validate
     * @return true if the number is valid or blank/null, false otherwise
     */
    private boolean isValidNumber(String number) {
        if (number == null || number.isBlank()) return true; 
        String phoneRegex = "^(\\+)?[0-9]{8,15}$";
        return number.matches(phoneRegex);
    }

    /**
     * Validates the format of a birthday string (dd.MM.yyyy).
     * @param birthday the birthday string to validate
     * @return true if the birthday is valid or blank/null, false otherwise
     */
    private boolean isValidBirthday(String birthday) {
        if (birthday == null || birthday.isBlank()) return true;

        String birthdayRegex = "^(0[1-9]|[12][0-9]|3[01])\\.(0[1-9]|1[0-2])\\.\\d{4}$";
        if (!birthday.matches(birthdayRegex)) return false;

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        try {
            LocalDate.parse(birthday, formatter);
            return true;
        } catch (DateTimeParseException ex) {
            return false;
        }
    }

    /**
     * Validates the age value.
     * @param age the age to validate
     * @return true if the age is between 0 and 119, false otherwise
     */
    private boolean isValidAge(int age) {
        return age >= 0 && age < 120;
    }
}