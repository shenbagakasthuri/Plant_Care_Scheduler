package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.User;
import com.examly.springapp.repository.UserRepository;
@Service
public class UserService {
   @Autowired
   UserRepository userRepository;
    @Autowired
    PasswordEncoder encoder;
    public void addUser(User user) {
        user.setPassword(encoder.encode(user.getPassword()));  
        userRepository.save(user);
        
    }

    public List<User> getUser(){
        return userRepository.findAll();
    }

     public User authenticate(String email,String password){
         return userRepository.findByEmail(email).filter(user->encoder.matches(password,user.getPassword())).orElse(null);
     }

}
