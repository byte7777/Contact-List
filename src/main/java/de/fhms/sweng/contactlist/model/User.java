package de.fhms.sweng.contactlist.model;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import org.springframework.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import jakarta.persistence.*;


@Entity
@Table(name = "users")
public class User {

    

    //db ref stuff
    //One User can one FriendList
    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL) // One User can have one FriendList
    //add cascade = CascadeType.ALL to save the friendlist with the user
    private FriendList friendList;  // Jeder User hat eine FriendList

    //One User can have one Address
    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
    private Address address; // Jeder User hat eine Adresse

    
    //primative attributes

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    protected int id; 
    protected String firstname;
    protected String lastname;
    protected int age;  //vielleicht age usw. als -1 deklaieren damit dass für validierung machen kann? 
    protected String birthday; 
    protected String number;
    protected String email;
    protected String password; 
    protected String notes; 

    //attributes with dep of other classes
    //
    // -->
    
    //@Autowired
    //protected Notfications notfiy;


    public User() {}
    
    //basis construtor 
    public User(String firstname, String lastname, int age) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.age = age;
    }

    @Autowired
    public User(Builder builder) {
        this.id = (int) builder.id;
        this.firstname = builder.firstname;
        this.lastname = builder.lastname;
        this.age = builder.age;
        this.birthday = builder.birthday;
        this.number = builder.number;
        this.email = builder.email;
        this.notes = builder.notes;
      //  this.address = builder.address;
       //this.friendList = builder.friendList;
      //  this.notfiy = builder.notfiy;
    }

    //get & setter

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
    public User setEmail(String email) {
        this.email = email;
        return this;
        }
    public String getNotes() {
        return notes;
    }
    public void setNotes(String notes) {
        this.notes = notes;
    }
  //  public Address getAddress() {
   //     return address; }
   
   // public void setAddress(Address address) {
  //      this.address = address;
 //   }
    public FriendList getFriendList() {
        return friendList;
    }
    public void setFriendList(FriendList friendList) {
        this.friendList = friendList;
    } /* 
    public Notfications getNotfiy() {
        return notfiy;
    }
    public void setNotfiy(Notfications notfiy) {
        this.notfiy = notfiy;
    }
    */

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
     //   result = prime * result + ((address == null) ? 0 : address.hashCode());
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
  /*      if (address == null) {
            if (other.address != null)
                return false;
        } else if (!address.equals(other.address))
            return false;
        if (friendList == null) {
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
    
    

}
