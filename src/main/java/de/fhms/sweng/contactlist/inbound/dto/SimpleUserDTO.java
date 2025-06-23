package de.fhms.sweng.contactlist.inbound.dto;

import java.time.LocalDate;

import de.fhms.sweng.contactlist.model.Role;

/**
 * Data Transfer Object (DTO) representing a simplified user.
 * <p>
 * Contains basic user information, contact details, friend list, address, role, and premium status.
 * Used for transferring user data between layers without exposing sensitive or unnecessary fields.
 * </p>
 */
public class SimpleUserDTO {

    /**
     * The unique identifier of the user.
     */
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
     * Additional notes about the user.
     */
    private String notes;

    /**
     * The user's friend list.
     */
    private FriendListDTO friendListDTO; //every user has one friend list

    /**
     * The user's address.
     */
    private AddressDTO addressDTO; //every user has one address

    /**
     * The user's role (e.g., USER, ADMIN).
     */
    private Role role;

    /**
     * Indicates if the user is a premium user.
     */
    private boolean isPremiumUser; //for better methoden implemention 

    /**
     * The date until which the user has premium status.
     */
    private LocalDate premiumUntil = null;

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
     */
    public void setId(int id) {
        this.id = id;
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
     */
    public void setFirstname(String firstname) {
        this.firstname = firstname;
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
     */
    public void setLastname(String lastname) {
        this.lastname = lastname;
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
     */
    public void setAge(int age) {
        this.age = age;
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
     */
    public void setBirthday(String birthday) {
        this.birthday = birthday;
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
     */
    public void setNumber(String number) {
        this.number = number;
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
     */
    public void setEmail(String email) {
        this.email = email;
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
     */
    public void setNotes(String notes) {
        this.notes = notes;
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
     */
    public void setFriendListDTO(FriendListDTO friendListDTO) {
        this.friendListDTO = friendListDTO;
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
     */
    public void setAddressDTO(AddressDTO addressDTO) {
        this.addressDTO = addressDTO;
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
     */
    public void setRole(Role role) {
        this.role = role;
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
     */
    public void setPremiumUser(boolean isPremiumUser) {
        this.isPremiumUser = isPremiumUser;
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
     */
    public void setPremiumUntil(LocalDate premiumUntil) {
        this.premiumUntil = premiumUntil;
    } 

}