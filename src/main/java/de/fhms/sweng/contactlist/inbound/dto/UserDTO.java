package de.fhms.sweng.contactlist.inbound.dto;

import de.fhms.sweng.contactlist.model.User;

public class UserDTO {
    private int id;
    private String firstname;
    private String lastname;
    private int age; // Default to -1 for validation purposes
    private String birthday;
    private String number;
    private String email;
    private String password;
    private String notes;

    private FriendListDTO friendListDTO; //every user has one friend list

   
    /* 
    public userDTO(User user) {
        this.id = user.getId();
        this.firstname = user.getFirstname();
        this.lastname = user.getLastname();
        this.age = user.getAge();
        this.birthday = user.getBirthday();
        this.number = user.getNumber();
        this.email = user.getEmail();
        this.notes = user.getNotes();
    }*/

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
    } //TODO NOCH CON ANAPPSEN

    public UserDTO() {
    this.friendListDTO = new FriendListDTO(); // Initialize with an empty FriendListDTO        
    }

    // Getters and Setters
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

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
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

    public int getUserId() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getUserId'");
    }
}