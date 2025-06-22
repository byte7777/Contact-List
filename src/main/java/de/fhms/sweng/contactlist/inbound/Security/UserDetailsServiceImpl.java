package de.fhms.sweng.contactlist.inbound.Security;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import de.fhms.sweng.contactlist.model.Exception.NotFoundException;
import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.outbound.UserRepository;

/**
 * Service implementation for loading user-specific data for Spring Security.
 * Retrieves user details from the database using the provided email address.
 * Converts the user entity to a {@link CustomUserDetails} object with granted authorities.
 */
@Service
public class UserDetailsServiceImpl implements UserDetailsService {
    @Autowired
    private UserRepository userRepository;
    
    /**
     * Loads the user by their email address.
     *
     * @param email the user's email address
     * @return UserDetails for authentication and authorization
     * @throws NotFoundException if the user is not found
     */
    @Override
    public UserDetails loadUserByUsername(String email) {
        User user = userRepository.findByEmail(email);
        if (user == null) {
            throw new NotFoundException("User not found with email: " + email);
        }

        List<GrantedAuthority> authorities = List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole().name()));

        return new CustomUserDetails(
            user.getId(),
            user.getEmail(),
            user.getPassword(),
            authorities
        );
    }
}