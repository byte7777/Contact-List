package de.fhms.sweng.contactlist.inbound.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

/**
 * Data Transfer Object (DTO) for user registration.
 * Contains all necessary fields and validation annotations for registering a new user,
 * including personal information, contact details, birthday, age, notes, and address.
 */
public class RegisterDTO {

    /**
     * The user's first name.
     * Must not be blank.
     */
    @NotBlank
    private String firstname;

    /**
     * The user's last name.
     * Must not be blank.
     */
    @NotBlank
    private String lastname;

    /**
     * The user's email address.
     * Must be a valid email format and not blank.
     */
    @Pattern(
        regexp = "^[\\wäöüÄÖÜß.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$",
        message = "Invalid Email-Addres"
    )
    @NotBlank
    private String email;

    /**
     * The user's password.
     * Must not be blank.
     */
    @NotBlank
    private String password;

    /**
     * The user's phone number.
     * Must be a valid phone number or empty.
     */
    @Pattern(
        regexp = "^$|^\\+?[0-9]{8,15}$",
        message = "Invalid phone-number"
    )
    private String number;

    /**
     * The user's birthday as a string (format: dd.MM.yyyy).
     * Must be a valid date or empty.
     */
    @Pattern(
        regexp = "^$|^([0-2][0-9]|3[0-1])\\.(0[1-9]|1[0-2])\\.\\d{4}$",
        message = "Invalid birthday"
    )
    private String birthday;

    /**
     * The user's age.
     * Must be between 0 and 100.
     */
    @Min(0)
    @Max(100)
    private int age;

    /**
     * Additional notes about the user.
     */
    private String notes;

    /**
     * The user's address information.
     */
    private AddressDTO addressDTO;

    /**
     * Default constructor.
     */
    public RegisterDTO() {}

    /**
     * Constructs a RegisterDTO with basic information.
     * @param firstname the user's first name
     * @param lastname the user's last name
     * @param email the user's email address
     * @param age the user's age
     */
    public RegisterDTO(String firstname, String lastname, String email, int age) {
        this.age = age;
        this.firstname = firstname;
        this.lastname = lastname;
        this.email = email;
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
     * @param firstname the first name to set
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
     * @param lastname the last name to set
     */
    public void setLastname(String lastname) {
        this.lastname = lastname;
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
     * @param email the email address to set
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Gets the user's password.
     * @return the password
     */
    public String getPassword() {
        return password;
    }

    /**
     * Sets the user's password.
     * @param password the password to set
     */
    public void setPassword(String password) {
        this.password = password;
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
     * @param number the phone number to set
     */
    public void setNumber(String number) {
        this.number = number;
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
     * @param birthday the birthday string to set
     */
    public void setBirthday(String birthday) {
        this.birthday = birthday;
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
     * @param age the age to set
     */
    public void setAge(int age) {
        this.age = age;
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
     * @param notes the notes to set
     */
    public void setNotes(String notes) {
        this.notes = notes;
    }

    /**
     * Gets the user's address information.
     * @return the address DTO
     */
    public AddressDTO getAddressDTO() {
        return addressDTO;
    }

    /**
     * Sets the user's address information.
     * @param addressDTO the address DTO to set
     */
    public void setAddressDTO(AddressDTO addressDTO) {
        this.addressDTO = addressDTO;
    }

}