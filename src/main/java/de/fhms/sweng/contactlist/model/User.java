package de.fhms.sweng.contactlist.model;
import java.util.Objects;

import org.springframework.*;
import org.springframework.boot.autoconfigure.domain.EntityScan; 



//TODO add @annotations !!

//@Entity
public class User {
    
    //primative attributes

    //@Id
    //@GeneratedValue
    protected int id; 
    protected String firstname;
    protected String lastname;
    protected int age; 
    protected String birthday; 
    protected String number;
    protected String email;
    protected String notes; 

    //attributes with dep of other classes
    protected Address address;
    protected FriendList friendList;
    protected Notfications notfiy;

    
    //basis construtor 
    public User(String firstname, int age) {
        this.firstname = firstname;
        this.age = age;
    }

    public User(int id, String firstname, String lastname, int age, String birthday, String number, String email,
            String notes, Address address, FriendList friendList, Notfications notfiy) {
        this.id = id;
        this.firstname = firstname;
        this.lastname = lastname;
        this.age = age;
        this.birthday = birthday;
        this.number = number;
        this.email = email;
        this.notes = notes;
        this.address = address;
        this.friendList = friendList;
        this.notfiy = notfiy;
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
    public void setEmail(String email) {
        this.email = email;
    }
    public String getNotes() {
        return notes;
    }
    public void setNotes(String notes) {
        this.notes = notes;
    }
    public Address getAddress() {
        return address;
    }
    public void setAddress(Address address) {
        this.address = address;
    }
    public FriendList getFriendList() {
        return friendList;
    }
    public void setFriendList(FriendList friendList) {
        this.friendList = friendList;
    }
    public Notfications getNotfiy() {
        return notfiy;
    }
    public void setNotfiy(Notfications notfiy) {
        this.notfiy = notfiy;
    }


    //other java stuff 
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + id;
        result = prime * result + ((firstname == null) ? 0 : firstname.hashCode());
        result = prime * result + ((lastname == null) ? 0 : lastname.hashCode());
        result = prime * result + age;
        result = prime * result + ((birthday == null) ? 0 : birthday.hashCode());
        result = prime * result + ((number == null) ? 0 : number.hashCode());
        result = prime * result + ((email == null) ? 0 : email.hashCode());
        result = prime * result + ((notes == null) ? 0 : notes.hashCode());
        result = prime * result + ((address == null) ? 0 : address.hashCode());
        result = prime * result + ((friendList == null) ? 0 : friendList.hashCode());
        result = prime * result + ((notfiy == null) ? 0 : notfiy.hashCode());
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
        if (friendList == null) {
            if (other.friendList != null)
                return false;
        } else if (!friendList.equals(other.friendList))
            return false;
        if (notfiy == null) {
            if (other.notfiy != null)
                return false;
        } else if (!notfiy.equals(other.notfiy))
            return false;
        return true;
    }
    @Override
    public String toString() {
        return "User [id=" + id + ", firstname=" + firstname + ", lastname=" + lastname + ", age=" + age + ", birthday="
                + birthday + ", number=" + number + ", email=" + email + ", notes=" + notes + ", address=" + address
                + ", friendList=" + friendList + ", notfiy=" + notfiy + "]";
    } 


    
    

}
