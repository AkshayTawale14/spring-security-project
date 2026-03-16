package com.techakshay.security.service;

import com.techakshay.security.entity.User;
import com.techakshay.security.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class UserService {

    private final  UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    public final AuthenticationManager authenticationManager;

    public final JwtService jwtService;


    public UserService(PasswordEncoder passwordEncoder, UserRepository userRepository, AuthenticationManager authenticationManager, JwtService jwtService) {
        this.passwordEncoder = passwordEncoder;
        this.userRepository = userRepository;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    public User register(User user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    public String varify(User user) {
        Authentication authenticate = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        user.getUsername(), user.getPassword())
        );

//        var u = userRepository.findByUsername(user.getUsername());
         if(authenticate.isAuthenticated())             // !Objects.isNull(u)
             return jwtService.generateToken(user);        // Return jwt token to userController login with String
         return "Failure";
    }
}
