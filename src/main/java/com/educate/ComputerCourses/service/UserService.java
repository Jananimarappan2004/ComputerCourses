package com.educate.ComputerCourses.service;

import com.educate.ComputerCourses.model.Users;
import com.educate.ComputerCourses.repository.UserDetailsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    UserDetailsRepository userDetailsRepository;


    BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);
    public Users addUser(Users user) {
        user.setPassword(encoder.encode(user.getPassword()));
        return userDetailsRepository.save(user);
    }
}

