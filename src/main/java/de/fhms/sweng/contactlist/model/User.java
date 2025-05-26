package de.fhms.sweng.contactlist.model;

import java.time.LocalDate;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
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
        this.age = age;
        return this;
    }
    public String getBirthday() {
        return birthday;
    }
    public User setBirthday(String birthday) {
        if (!isValidBirthday(birthday)) {
            throw new IllegalArgumentException("Illegal birthday: " + birthday);
        }
        this.birthday = birthday;
        return this;
    }
    public String getNumber() {
        return number;
    }
    
    public User setNumber(String number) {
         if (!isValidNumber(number)) {
            throw new IllegalArgumentException("Illegal Handynummer: " + number); }
        this.number = number;
        return this;
    }
    public String getEmail() {
        return email;
    }
    public User setEmail(String email) {
        if (!isValidEmail(email)) {
            throw new IllegalArgumentException("Illegal E-Mail: " + email);
        }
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
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result;
        result = prime * result + ((firstname == null) ? 0 : firstname.hashCode());
        result = prime * result + ((lastname == null) ? 0 : lastname.hashCode());
        result = prime * result + age;
        result = prime * result + ((birthday == null) ? 0 : birthday.hashCode());
        result = prime * result + ((number == null) ? 0 : number.hashCode());
        result = prime * result + ((email == null) ? 0 : email.hashCode());
        result = prime * result + ((notes == null) ? 0 : notes.hashCode());
        result = prime * result + ((address == null) ? 0 : address.hashCode());
      //  result = prime * result + ((friendList == null) ? 0 : friendList.hashCode());
      //  result = prime * result + ((notfiy == null) ? 0 : notfiy.hashCode());
        return result;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        User other = (User) obj;
        if (id != other.id)
            return false;
        if (firstname == null) {
            if (other.firstname != null)
                return false;
        } else if (!firstname.equals(other.firstname))
            return false;
        if (lastname == null) {
            if (other.lastname != null)
                return false;
        } else if (!lastname.equals(other.lastname))
            return false;
        if (age != other.age)
            return false;
        if (birthday == null) {
            if (other.birthday != null)
                return false;
        } else if (!birthday.equals(other.birthday))
            return false;
        if (number == null) {
            if (other.number != null)
                return false;
        } else if (!number.equals(other.number))
            return false;
        if (email == null) {
            if (other.email != null)
                return false;
        } else if (!email.equals(other.email))
            return false;
        if (notes == null) {
            if (other.notes != null)
                return false;
        } else if (!notes.equals(other.notes))
            return false;
        if (address == null) {
            if (other.address != null)
                return false;
        } else if (!address.equals(other.address))
            return false;
  /*      if (friendList == null) {
            if (other.friendList != null)
                return false;
        } else if (!friendList.equals(other.friendList))
            return false;
        if (notfiy == null) {
            if (other.notfiy != null)
                return false;
        } else if (!notfiy.equals(other.notfiy))
            return false; */ 
        return true;
    }
    /* 
    @Override
    public String toString() {
        return "User [id=" + id + ", firstname=" + firstname + ", lastname=" + lastname + ", age=" + age + ", birthday="
                + birthday + ", number=" + number + ", email=" + email + ", notes=" + notes + ", address=" 
                , address="  + address + ", friendList=" + friendList + ", notfiy=" + notfiy + "]";
    } 
    */

    @Override
    public String toString() {
        return "User [id=" + id + ", firstname=" + firstname + ", lastname=" + lastname + ", age=" + age + ", birthday="
                + birthday + ", number=" + number + ", email=" + email + ", password=" + password + ", notes=" + notes
                + "]";
    }


    //TODO
    //Noch Validierungsmehtoden für email, age und brithday usw machen
    //auch hinzu dass umlaute ä,ö,ü usw nicht erlaubt sind !
    //TODO

    private boolean isValidEmail(String email) {
        // Regex erlaubt Umlaute im lokalen Teil
        String emailRegex = "^[\\wäöüÄÖÜß.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$";
        return email != null && email.matches(emailRegex);
    }

    private boolean isValidNumber(String number) {
        String phoneRegex = "^(\\+49|0)[1-9][0-9]{8,14}$";
        return number != null && number.matches(phoneRegex);
    }
    
    private boolean isValidBirthday(String birthday) {
        String birthdayRegex = "^([0-2][0-9]|3[0-1])\\.(0[1-9]|1[0-2])\\.\\d{4}$";
        return birthday != null && birthday.matches(birthdayRegex);
    }

   


   
    

}
