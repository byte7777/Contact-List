package de.fhms.sweng.contactlist.inbound.Security;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.model.Exception.NotFoundException;
import de.fhms.sweng.contactlist.outbound.UserRepository;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {
private UserRepository userRepository;
    
@Override
    public UserDetails loadUserByUsername(String email) {
        User user = userRepository.findByEmail(email);
        if (user != null) {
            return org.springframework.security.core.userdetails.User
            .withUsername(user.getEmail())
            .password(user.getPasswordHash())
            .build();
        }
        else {
            throw new NotFoundException("Internal Server error with " + email);
            }
        }
    }

