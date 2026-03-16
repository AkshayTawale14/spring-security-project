package com.techakshay.security.controller;

import com.techakshay.security.entity.User;
import com.techakshay.security.repository.UserRepository;
import com.techakshay.security.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Objects;

@RestController
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserService userService;

//    public UserController(UserService userService) {
//        this.userService = userService;
//    }


    @PostMapping("register")
    public User register(@RequestBody User user){

//        return userRepository.save(user);
          return userService.register(user);
    }

    @PostMapping("/login")
    public  String login(@RequestBody User user){
        return userService.varify(user);

    }


}
