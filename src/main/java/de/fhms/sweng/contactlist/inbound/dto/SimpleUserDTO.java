package de.fhms.sweng.contactlist.inbound.dto;

import java.time.LocalDate;

import de.fhms.sweng.contactlist.model.Role;


/**
 * Data Transfer Object (DTO) representing a simplified user.
 * Contains basic user information, contact details, friend list, address, role, and premium status.
 */
public class SimpleUserDTO {

     private int id;
    private String firstname;
    private String lastname;
    private int age; 
    private String birthday;
    private String number;
    private String email;
    private String notes;
    private FriendListDTO friendListDTO; //every user has one friend list
    private AddressDTO addressDTO; //every user has one address
    private Role role;
    private boolean isPremiumUser; //for better methoden implemention 
    private LocalDate premiumUntil = null;

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getFirstname() {
        return firstname;
    }
    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }
    public String getLastname() {
        return lastname;
    }
    public void setLastname(String lastname) {
        this.lastname = lastname;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public String getBirthday() {
        return birthday;
    }
    public void setBirthday(String birthday) {
        this.birthday = birthday;
    }
    public String getNumber() {
        return number;
    }
    public void setNumber(String number) {
        this.number = number;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getNotes() {
        return notes;
    }
    public void setNotes(String notes) {
        this.notes = notes;
    }
    public FriendListDTO getFriendListDTO() {
        return friendListDTO;
    }
    public void setFriendListDTO(FriendListDTO friendListDTO) {
        this.friendListDTO = friendListDTO;
    }
    public AddressDTO getAddressDTO() {
        return addressDTO;
    }
    public void setAddressDTO(AddressDTO addressDTO) {
        this.addressDTO = addressDTO;
    }
    public Role getRole() {
        return role;
    }
    public void setRole(Role role) {
        this.role = role;
    }
    public boolean isPremiumUser() {
        return isPremiumUser;
    }
    public void setPremiumUser(boolean isPremiumUser) {
        this.isPremiumUser = isPremiumUser;
    }
    public LocalDate getPremiumUntil() {
        return premiumUntil;
    }
    public void setPremiumUntil(LocalDate premiumUntil) {
        this.premiumUntil = premiumUntil;
    } 

    
}
