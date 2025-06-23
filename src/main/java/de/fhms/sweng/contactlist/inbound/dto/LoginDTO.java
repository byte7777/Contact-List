package de.fhms.sweng.contactlist.inbound.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

/**
 * Data Transfer Object (DTO) for user login information.
 * <p>
 * This class encapsulates the user's email and password
 * required for authentication purposes.
 * </p>
 *
 * <p>
 * Validation constraints:
 * <ul>
 *   <li>{@code email}: Must be a valid email address and not blank.</li>
 *   <li>{@code password}: Must not be blank.</li>
 * </ul>
 * </p>
 */
public class LoginDTO {
    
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
    
}