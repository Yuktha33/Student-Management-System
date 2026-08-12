package com.example.StudentManagement.service;

import com.example.StudentManagement.Repository.StudentRepo;
import com.example.StudentManagement.model.StudentModel;
import com.example.StudentManagement.model.UserPrincipal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService implements UserDetailsService {
    @Autowired
    StudentRepo studentRepo;
    @Override
    public UserDetails loadUserByUsername(String name) throws UsernameNotFoundException {
        StudentModel studentModel=studentRepo.findByName(name);
        if(studentModel==null){
            System.out.println("Student not found");
            throw new UsernameNotFoundException("student not found");
        }
    return new UserPrincipal(studentModel);
    }
}
