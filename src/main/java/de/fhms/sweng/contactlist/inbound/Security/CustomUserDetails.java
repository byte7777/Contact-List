package de.fhms.sweng.contactlist.inbound.Security;

import java.util.Collection;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

/**
 * Custom implementation of {@link UserDetails} for Spring Security.
 * Represents authenticated user details including user ID, email, password hash, and authorities.
 */
public class CustomUserDetails implements UserDetails {
    private final int id;
    private final String email;
    private final String passwordHash;
    private final Collection<? extends GrantedAuthority> authorities;

    /**
     * Constructs a new CustomUserDetails instance.
     *
     * @param id the user ID
     * @param email the user's email address
     * @param passwordHash the hashed password
     * @param authorities the granted authorities for the user
     */
    public CustomUserDetails(int id, String email, String passwordHash, Collection<? extends GrantedAuthority> authorities) {
        this.id = id;
        this.email = email;
        this.passwordHash = passwordHash;
        this.authorities = authorities;
    }

    /**
     * Gets the user ID.
     *
     * @return the user ID
     */
    public int getId() {
        return id;
    }

    /**
     * Gets the user's email address.
     *
     * @return the email address
     */
    public String getEmail(){
        return email;
    }

    @Override public String getUsername() { return email; }
    @Override public String getPassword() { return passwordHash; }
    @Override public Collection<? extends GrantedAuthority> getAuthorities() { return authorities; }
    @Override public boolean isAccountNonExpired() { return true; }
    @Override public boolean isAccountNonLocked() { return true; }
    @Override public boolean isCredentialsNonExpired() { return true; }
    @Override public boolean isEnabled() { return true; }
}