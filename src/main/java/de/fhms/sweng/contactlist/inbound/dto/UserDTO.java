package de.fhms.sweng.contactlist.inbound.dto;

import java.time.LocalDate;

import de.fhms.sweng.contactlist.model.Role;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
/**
Data Transfer Object (DTO) representing a user.
Contains user information such as personal details, contact information, friend list, address, role, premium status, and message count.
Includes validation annotations for fields like birthday, phone number, and email. */
public class UserDTO {
   
    private int id;
   
    @Size(min = 2, max = 40)
    private String firstname;
   
    @Size(min = 2, max = 40)
    private String lastname;
   
    private int age; 
    @Pattern(
        regexp = "\"^(0[1-9]|[12][0-9]|3[01])\\\\.(0[1-9]|1[0-2])\\\\.\\\\d{4}$\";",
        message = "Invalid Birthday"
    )
    private String birthday;
    @Pattern(
        regexp = "^(\\+49|0)[1-9][0-9]{8,14}$",
        message = "Invalid Phonenumber"
    )
    private String number;

    @Pattern(
        regexp = "^[\\wäöüÄÖÜß.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$",
        message = "Invalid Email-Address")
    private String email;
   
    private String password;
   
    @Size(max = 300)
    private String notes;

    private FriendListDTO friendListDTO; //every user has one friend list
    private AddressDTO addressDTO; //every user has one address
    private Role role;
    private boolean isPremiumUser; //for better methoden implemention 
    private LocalDate premiumUntil = null; 
    private int messageCount = 0; //TODO: Implement message count into the createDTO methods
   

    // Parameterized constructor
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
        this.friendListDTO = new FriendListDTO(); // Initialize with an empty FriendListDTO
    } 


    public UserDTO() {
    this.friendListDTO = new FriendListDTO();
     // Initialize with an empty FriendListDTO        
    }

    public UserDTO(int id, String firstname, String lastname, String email, int age) {
        this.id = id;
        this.firstname = firstname;
        this.lastname = lastname;
        this.age = age;
        this.email = email;
    }

    public UserDTO(int id, String fristname) {
        this.id = id;
        this.firstname = fristname;
    }
 

    // Getters and Setters
    public int getId() {
        return id;
    }

    public UserDTO setId(int id) {
        this.id = id;
        return this;
    }

    public String getFirstname() {
        return firstname;
    }

    public UserDTO setFirstname(String firstname) {
        this.firstname = firstname;
        return this;
    }

    public String getLastname() {
        return lastname;
    }

    public UserDTO setLastname(String lastname) {
        this.lastname = lastname;
        return this;
    }

    public int getAge() {
        return age;
    }

    public UserDTO setAge(int age) {
        this.age = age;
        return this;
    }

    public String getBirthday() {
        return birthday;
    }

    public UserDTO setBirthday(String birthday) {
        this.birthday = birthday;
        return this;
    }

    public String getNumber() {
        return number;
    }

    public UserDTO setNumber(String number) {
        this.number = number;
        return this;
    }

    public String getEmail() {
        return email;
    }

    public UserDTO setEmail(String email) {
        this.email = email;
        return this;
    }

    public String getPassword() {
        return password;
    }

    public UserDTO setPassword(String password) {
        this.password = password;
        return this;
    }

    public String getNotes() {
        return notes;
    }

    public UserDTO setNotes(String notes) {
        this.notes = notes;
        return this;
    }


    public FriendListDTO getFriendListDTO() {
        return friendListDTO;
    }

    public UserDTO setFriendListDTO(FriendListDTO friendListDTO) {
        this.friendListDTO = friendListDTO;
        return this;
    }

    public AddressDTO getAddressDTO() {
        return addressDTO;
    }

    public UserDTO setAddressDTO(AddressDTO addressDTO) {
        this.addressDTO = addressDTO;
        return this;
    }

    public Role getRole() {
        return role;
    }

    public UserDTO setRole(Role role) {
        this.role = role;
        return this;
    }

    public boolean isPremiumUser() {
        return isPremiumUser;
    }

    public UserDTO setPremiumUser(boolean isPremiumUser) {
        this.isPremiumUser = isPremiumUser;
        return this;
    }

    public LocalDate getPremiumUntil() {
        return premiumUntil;
    }

    public UserDTO setPremiumUntil(LocalDate premiumUntil) {
        this.premiumUntil = premiumUntil;
        return this;
    }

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