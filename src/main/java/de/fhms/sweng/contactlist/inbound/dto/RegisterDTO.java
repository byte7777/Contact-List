package de.fhms.sweng.contactlist.inbound.dto;


import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;


/**
 * Data Transfer Object (DTO) for user registration.
 * Contains all necessary fields and validation annotations for registering a new user,
 * including personal information, contact details, birthday, age, notes, and address.
 */
public class RegisterDTO {

    @NotBlank
    //@Size(min = 2, max = 40)
    private String firstname;

    @NotBlank
    //@Size(min = 2, max = 40)
    private String lastname;

    @Pattern(
        regexp = "^[\\wäöüÄÖÜß.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$",
        message = "Invalid Email-Addres"
    )
    @NotBlank
    private String email;

    @NotBlank
    private String password;

        @Pattern(
        regexp = "^$|^\\+?[0-9]{8,15}$",
        message = "Invalid phone-number"
    )
    private String number;

    @Pattern(
        regexp = "^$|^([0-2][0-9]|3[0-1])\\.(0[1-9]|1[0-2])\\.\\d{4}$",
        message = "Invalid birthday"
    )
    private String birthday;

    @Min(0)
    @Max(100)
    private int age;

   // @Size(max = 300)
    private String notes; 

    private AddressDTO addressDTO;


    public RegisterDTO() {}

    public RegisterDTO(String firstname, String lastname, String email, int age) {
        this.age = age;
        this.firstname = firstname;
        this.lastname = lastname;
        this.email = email;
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

   public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public String getBirthday() {
        return birthday;
    }

    public void setBirthday(String birthday) {
        this.birthday = birthday;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public AddressDTO getAddressDTO() {
        return addressDTO;
    }

    public void setAddressDTO(AddressDTO addressDTO) {
        this.addressDTO = addressDTO;
    }

    

}

