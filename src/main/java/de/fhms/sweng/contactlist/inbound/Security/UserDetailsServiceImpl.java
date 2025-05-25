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

@Service
public class UserDetailsServiceImpl implements UserDetailsService {
@Autowired
private UserRepository userRepository;
    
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
        user.getPasswordHash(),
        authorities
    );
    }
}
