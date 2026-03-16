package com.techakshay.security.service;

import com.techakshay.security.CustomUserDetails;
import com.techakshay.security.entity.User;
import com.techakshay.security.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import java.util.Objects;

@Component
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username);
        if(Objects.isNull(user)){
            System.out.println("User Not Available...");
            throw new UsernameNotFoundException("User not found..");
        }
        return new CustomUserDetails(user);

//        return org.springframework.security.core.userdetails.User.builder()
//                .username(user.getUsername())
//                .password(user.getPassword())
//                .roles(user.getRole())  // Converts "ADMIN" -> "ROLE_ADMIN"
//                .build();

    }
}
