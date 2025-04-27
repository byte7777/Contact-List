package de.fhms.sweng.contactlist.model;

public class Builder {

    public int id;
     public String firstname;
     public String lastname;
     public int age;
     public String birthday;
     public String number;
     public String email;
     public String notes;
     public Address address;
     public FriendList friendList;
     public Notfications notfiy;


    public User build() {
        return new User(this);
    }


   // public Builder setId(Long id) {
  //      this.id = id;
   //     return this;
 //   }

    public Builder setFirstname(String firstname) {
        this.firstname = firstname;
        return this;
    }

    public Builder setLastname(String lastname) {
        this.lastname = lastname;
        return this;
    }

    public Builder setAge(int age) {
        this.age = age;
        return this;
    }

    public Builder setBirthday(String birthday) {
        this.birthday = birthday;
        return this;
    }

    public Builder setNumber(String number) {
        this.number = number;
        return this;
    }

    public Builder setEmail(String email) {
        this.email = email;
        return this;
    }

    public Builder setNotes(String notes) {
        this.notes = notes;
        return this;
    }

    public Builder setAddress(Address address) {
        this.address = address;
        return this;
    }

    public Builder setFriendList(FriendList friendList) {
        this.friendList = friendList;
        return this;
    }

    public Builder setNotfiy(Notfications notfiy) {
        this.notfiy = notfiy;
        return this;
    }
}
