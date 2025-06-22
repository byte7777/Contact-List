
package de.fhms.sweng.contactlist.inbound.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

/**
 * Data Transfer Object (DTO) for user login information.
 * <p>
 * This class encapsulates the user's email and password
 * required for authentication purposes.
 */
public class LoginDTO {
    
    @Pattern(
        regexp = "^[\\wäöüÄÖÜß.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$",
        message = "Invalid Email-Addres"
    )
    @NotBlank
    private String email;
    
    @NotBlank
    private String password;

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
    
    
}

