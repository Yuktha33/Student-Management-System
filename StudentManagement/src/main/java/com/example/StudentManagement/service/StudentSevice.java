package com.example.StudentManagement.service;

import com.example.StudentManagement.Repository.StudentRepo;
import com.example.StudentManagement.dto.LoginRequest;
import com.example.StudentManagement.model.StudentModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class StudentSevice {
        @Autowired
        StudentRepo repo;
        @Autowired
        BCryptPasswordEncoder bCryptPasswordEncoder;
        @Autowired
        AuthenticationManager authenticationManager;
        @Autowired
        JwtService jwtService;

        public Page<StudentModel> getstudents(int page,int size,String sortBy,String direction){

            Sort sort;
            if(direction.equalsIgnoreCase("desc")){
                sort=Sort.by(sortBy).descending();
            }
            else{
                sort=Sort.by(sortBy).ascending();
            }

            Pageable pageable= PageRequest.of(page,size,sort);
            Page<StudentModel> result=repo.findAll(pageable);
            return result;
        }

        public StudentModel getstudent(int id){
            return repo.findById(id).orElse(null);
        }

        public StudentModel insertstudent(StudentModel studentModel){
            return repo.save(studentModel);
        }

        public StudentModel updatestudent(int id,StudentModel studentModel){
            StudentModel existingstudent= repo.findById(id).orElseThrow(()->new RuntimeException("student not found"));
            existingstudent.setName(studentModel.getName());
            existingstudent.setCourse(studentModel.getCourse());
            existingstudent.setEmail(studentModel.getEmail());
            return repo.save(existingstudent);
        }
        public void deletestudent(int id){
            repo.deleteById(id);
        }
        public String register(StudentModel studentModel){
            studentModel.setPassword(bCryptPasswordEncoder.encode(studentModel.getPassword()));
            repo.save(studentModel);
            return "Registered Successfully";
        }
        public String login(LoginRequest loginRequest){
            Authentication authentication=authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequest.getUsername(),loginRequest.getPassword()));
            return jwtService.generateToken(loginRequest.getUsername());
        }
        public List<StudentModel> searchStudents(String name){
            return repo.findByNameContainingIgnoreCase(name);
        }
    }


