package com.example.StudentManagement.service;

import com.example.StudentManagement.Repository.UserRepo;
import com.example.StudentManagement.model.Users;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    UserRepo repo;
    BCryptPasswordEncoder bCryptPasswordEncoder=new BCryptPasswordEncoder(12);
    public Users register(Users user){

        user.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));
        return repo.save(user);
    }
}
