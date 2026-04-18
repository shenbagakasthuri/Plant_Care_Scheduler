package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.configuration.JwtUtil;
import com.examly.springapp.model.User;
import com.examly.springapp.service.UserService;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    UserService userService;
    
    @PostMapping("/register")
    public String addUser(@RequestBody User user){
         userService.addUser(user);
         return "Registed User Successfully";
    }

    @GetMapping()
    public List<User> getUser(){
        return userService.getUser();
    }
       
    @PostMapping("/login")
    public String login(@RequestParam String email,@RequestParam String password){
        User user=userService.authenticate(email, password);
        if(user!=null){
            String token=JwtUtil.generateToken(user.getEmail());
            System.out.println("Generated JWT Token: "+token);
            return "Logged in";
        }
        else{
            return "Invalid";
        }
    }

}
