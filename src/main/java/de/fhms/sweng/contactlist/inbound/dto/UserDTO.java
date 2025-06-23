package de.fhms.sweng.contactlist.inbound.dto;

import java.time.LocalDate;

import de.fhms.sweng.contactlist.model.Role;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * Data Transfer Object (DTO) representing a user.
 * <p>
 * Contains user information such as personal details, contact information, friend list, address, role, premium status, and message count.
 * Includes validation annotations for fields like birthday, phone number, and email.
 * </p>
 */
public class UserDTO {

    /**
     * The unique identifier of the user.
     */
    private int id;

    /**
     * The user's first name.
     * Must be between 2 and 40 characters.
     */
    @Size(min = 2, max = 40)
    private String firstname;

    /**
     * The user's last name.
     * Must be between 2 and 40 characters.
     */
    @Size(min = 2, max = 40)
    private String lastname;

    /**
     * The user's age.
     */
    private int age;

    /**
     * The user's birthday as a string (format: dd.MM.yyyy).
     */
    @Pattern(
        regexp = "^$|^([0-2][0-9]|3[0-1])\\.(0[1-9]|1[0-2])\\.\\d{4}$",
        message = "Invalid birthday"
    )
    private String birthday;

    /**
     * The user's phone number.
     */
    @Pattern(
        regexp = "^(\\+49|0)[1-9][0-9]{8,14}$",
        message = "Invalid Phonenumber"
    )
    private String number;

    /**
     * The user's email address.
     */
    @Pattern(
        regexp = "^[\\wäöüÄÖÜß.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$",
        message = "Invalid Email-Address")
    private String email;

    /**
     * The user's password.
     */
    private String password;

    /**
     * Additional notes about the user.
     * Maximum 300 characters.
     */
    @Size(max = 300)
    private String notes;

    /**
     * The user's friend list.
     */
    private FriendListDTO friendListDTO;

    /**
     * The user's address.
     */
    private AddressDTO addressDTO;

    /**
     * The user's role (e.g., USER, ADMIN).
     */
    private Role role;

    /**
     * Indicates if the user is a premium user.
     */
    private boolean isPremiumUser;

    /**
     * The date until which the user has premium status.
     */
    private LocalDate premiumUntil = null;

    /**
     * The number of messages sent by the user.
     */
    private int messageCount = 0;

    /**
     * Parameterized constructor for UserDTO.
     * @param id the user ID
     * @param firstname the user's first name
     * @param lastname the user's last name
     * @param age the user's age
     * @param birthday the user's birthday
     * @param number the user's phone number
     * @param email the user's email address
     * @param password the user's password
     * @param notes additional notes about the user
     */
    public UserDTO(int id, String firstname, String lastname, int age, String birthday, String number, String email, String password, String notes) {
        this.id = id;
        this.firstname = firstname;
        this.lastname = lastname;
        this.age = age;
        this.birthday = birthday;
        this.number = number;
        this.email = email;
        this.password = password;
        this.notes = notes;
        this.friendListDTO = new FriendListDTO();
    }

    /**
     * Default constructor.
     */
    public UserDTO() {
        this.friendListDTO = new FriendListDTO();
    }

    /**
     * Constructor with basic user info.
     * @param id the user ID
     * @param firstname the user's first name
     * @param lastname the user's last name
     * @param email the user's email address
     * @param age the user's age
     */
    public UserDTO(int id, String firstname, String lastname, String email, int age) {
        this.id = id;
        this.firstname = firstname;
        this.lastname = lastname;
        this.age = age;
        this.email = email;
    }

    /**
     * Constructor with ID and first name.
     * @param id the user ID
     * @param fristname the user's first name
     */
    public UserDTO(int id, String fristname) {
        this.id = id;
        this.firstname = fristname;
    }

    // Getters and Setters

    /**
     * Gets the user's ID.
     * @return the user ID
     */
    public int getId() {
        return id;
    }

    /**
     * Sets the user's ID.
     * @param id the user ID
     * @return this UserDTO instance
     */
    public UserDTO setId(int id) {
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
     * @return this UserDTO instance
     */
    public UserDTO setFirstname(String firstname) {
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
     * @return this UserDTO instance
     */
    public UserDTO setLastname(String lastname) {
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
     * @param age the age
     * @return this UserDTO instance
     */
    public UserDTO setAge(int age) {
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
     * @param birthday the birthday string
     * @return this UserDTO instance
     */
    public UserDTO setBirthday(String birthday) {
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
     * @return this UserDTO instance
     */
    public UserDTO setNumber(String number) {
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
     * @return this UserDTO instance
     */
    public UserDTO setEmail(String email) {
        this.email = email;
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
     * Sets the user's password.
     * @param password the password
     * @return this UserDTO instance
     */
    public UserDTO setPassword(String password) {
        this.password = password;
        return this;
    }

    /**
     * Gets additional notes about the user.
     * @return the notes
     */
    public String getNotes() {
        return notes;
    }

    /**
     * Sets additional notes about the user.
     * @param notes the notes
     * @return this UserDTO instance
     */
    public UserDTO setNotes(String notes) {
        this.notes = notes;
        return this;
    }

    /**
     * Gets the user's friend list DTO.
     * @return the friend list DTO
     */
    public FriendListDTO getFriendListDTO() {
        return friendListDTO;
    }

    /**
     * Sets the user's friend list DTO.
     * @param friendListDTO the friend list DTO
     * @return this UserDTO instance
     */
    public UserDTO setFriendListDTO(FriendListDTO friendListDTO) {
        this.friendListDTO = friendListDTO;
        return this;
    }

    /**
     * Gets the user's address DTO.
     * @return the address DTO
     */
    public AddressDTO getAddressDTO() {
        return addressDTO;
    }

    /**
     * Sets the user's address DTO.
     * @param addressDTO the address DTO
     * @return this UserDTO instance
     */
    public UserDTO setAddressDTO(AddressDTO addressDTO) {
        this.addressDTO = addressDTO;
        return this;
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
     * @param role the role
     * @return this UserDTO instance
     */
    public UserDTO setRole(Role role) {
        this.role = role;
        return this;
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
     * @return this UserDTO instance
     */
    public UserDTO setPremiumUser(boolean isPremiumUser) {
        this.isPremiumUser = isPremiumUser;
        return this;
    }

    /**
     * Gets the date until which the user has premium status.
     * @return the premium expiration date
     */
    public LocalDate getPremiumUntil() {
        return premiumUntil;
    }

    /**
     * Sets the date until which the user has premium status.
     * @param premiumUntil the premium expiration date
     * @return this UserDTO instance
     */
    public UserDTO setPremiumUntil(LocalDate premiumUntil) {
        this.premiumUntil = premiumUntil;
        return this;
    }

    /**
     * Gets the number of messages sent by the user.
     * @return the message count
     */
    public int getMessageCount() {
        return messageCount;
    }

    /**
     * Sets the number of messages sent by the user.
     * @param messageCount the message count to set
     * @return this UserDTO instance
     */
    public UserDTO setMessageCount(int messageCount) {
        this.messageCount = messageCount;
        return this;
    }

    /**
     * Returns a string representation of the UserDTO.
     * @return a string with user details
     */
    @Override
    public String toString() {
        return "UserDTO{" +
                "id=" + id +
                ", firstname='" + firstname + '\'' +
                ", lastname='" + lastname + '\'' +
                ", age=" + age +
                ", birthday='" + birthday + '\'' +
                ", number='" + number + '\'' +
                ", email='" + email + '\'' +
                ", notes='" + notes + '\'' +
                '}';
    }
}