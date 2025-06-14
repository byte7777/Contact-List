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


@Entity
@Table(name = "users")
public class User {
    /* 
    //db ref stuff
    //One User can one FriendList
    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL) // One User can have one FriendList
    //add cascade = CascadeType.ALL to save the friendlist with the user
    private FriendList friendList;  // Jeder User hat eine FriendList

    //One User can have one Address
    @OneToOne(cascade = CascadeType.ALL)
    private Address address; // Jeder User hat eine Adresse
    */

    //One User can one FriendList
    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
    private FriendList friendList;

    //One User can have one Address
    @OneToOne(cascade = CascadeType.ALL)
    private Address address;

    @OneToMany( mappedBy = "sender", cascade = CascadeType.ALL)
    private List<FriendRequest> friendReqeustSender;

    @OneToMany( mappedBy = "receiver", cascade = CascadeType.ALL)
    private List<FriendRequest> friendReqeustRecv;
    
    //primative attributes

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id; 
    private String firstname;
    private String lastname;
    private int age;  
    private String birthday; 
    private String number;
    private String email;
    private String password; 
    @Lob //bigger size 
    private String notes; //TODO IMPLEMENT
    @Enumerated(EnumType.STRING)
    private Role role = Role.USER; 
    private boolean isPremiumUser = false; //for better methoden implemention 
    private LocalDate premiumUntil = null;
    private int messageCounter = 0;
    //attributes with dep of other classes
    //
    // -->
    

    public User() {}
    
    //basis construtor 
    public User(String firstname, String lastname, int age, String email) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.age = age;
        if (!isValidEmail(email)) {
            throw new IllegalArgumentException("Invalid E-Mail-Adresse: " + email);
        }
        this.email = email;
    }

    //get & setter

    public int getId() {
        return id;
    }
    public User setId(int id) {
        this.id = id;
        return this;
    }
    public String getFirstname() {
        return firstname;
    }
    public User setFirstname(String firstname) {
        this.firstname = firstname;
        return this;
    }
    public String getLastname() {
        return lastname;
    }
    public User setLastname(String lastname) {
        this.lastname = lastname;
        return this;
    }
    public int getAge() {
        return age;
    }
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
    public String getBirthday() {
        return birthday;
    }
    public User setBirthday(String birthday) {

        if (birthday == null) {
        return this;
    } // its allowed to have a null birthday

        if (!isValidBirthday(birthday)) {
           throw new IllegalArgumentException("Illegal birthday: " + birthday);}

        this.birthday = birthday;
        return this;
    }
    public String getNumber() {
        return number;
    }
    
    public User setNumber(String number) {
   if (number == null)  {
    this.number = number;
    return this; 
    } // its allowed to have a null number

    if (!isValidNumber(number)) {
            throw new IllegalArgumentException("Illegal Handynummer: " + number); }
        this.number = number;
        return this;
    }

    public String getEmail() {
        return email;
    }

    public User setEmail(String email) {
    if (email == null) return this; // its allowed to have a null number
       if (!isValidEmail(email)) {
            throw new IllegalArgumentException("Illegal E-Mail: " + email); }
        this.email = email;
        return this;
        }

    public String getNotes() {
        return notes;
    }
    public User setNotes(String notes) {
        this.notes = notes;
        return this;
    }
    public Address getAddress() {
        return address;
    }
    public User setAddress(Address address) {
        this.address = address;
        return this;
    }
    public FriendList getFriendList() {
        if (friendList == null) {
            friendList = new FriendList();
        }
        return friendList;
    }
    public User setFriendList(FriendList friendList) {
        this.friendList = friendList;
        return this;
    } 
    
    public User setPassword(String password){
        this.password = password;
        return this; 
    }

    public String getPassword() {
        return password; 
    }

    public Role getRole() {
        return role;
    }

    public User setRole(Role role) {
        this.role = role;
        return this;
    }
    
    public String getPasswordHash() {
        PasswordEncoder encoder = new BCryptPasswordEncoder();
        return encoder.encode(password);
    }

    public User setPremiumUntil(LocalDate preiumUntil) {
        this.premiumUntil = preiumUntil;
        return this;
    }

     public int getMessageCounter() {
        return messageCounter;
    }

    public void setMessageCounter(int messageCounte) {
        this.messageCounter = messageCounte;
    }
    
    public LocalDate getPremiumUntil() {
        return premiumUntil;
    }

    public boolean isPremiumUser() {
        return isPremiumUser;
    }

    public User setPremiumUser(boolean isPremiumUser) {
        this.isPremiumUser = isPremiumUser;
        return this;
    }


    //other java stuff 
   
    @Generated("jacoco-exclude")
    @Override
    public String toString() {
        return "User [id=" + id + ", firstname=" + firstname + ", lastname=" + lastname + ", age=" + age + ", birthday="
                + birthday + ", number=" + number + ", email=" + email + ", password=" + password + ", notes=" + notes
                + "]";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return id == user.id;
    }

    @Generated("jacoco-exclude")
    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    private boolean isValidEmail(String email) {
        // Regex erlaubt Umlaute im lokalen Teil
        String emailRegex = "^[\\wäöüÄÖÜß.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$";
        return email.matches(emailRegex);
    }

    private boolean isValidNumber(String number) {
    if (number == null || number.isBlank()) return true; // ← wichtig!
    String phoneRegex = "^(\\+)?[0-9]{8,15}$";
    return number.matches(phoneRegex);
}

    
   private boolean isValidBirthday(String birthday) {
    if (birthday == null || birthday.isBlank()) return true; // ← das hier ist entscheidend!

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



    private boolean isValidAge(int age) {
       return age >= 0 && age < 120;
    }

}

