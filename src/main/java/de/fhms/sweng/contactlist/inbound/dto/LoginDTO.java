
package de.fhms.sweng.contactlist.inbound.dto;


/**
 * Data Transfer Object (DTO) for user login information.
 * <p>
 * This class encapsulates the user's email and password
 * required for authentication purposes.
 */
public class LoginDTO {
    private String email;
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

