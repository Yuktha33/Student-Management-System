package com.example.StudentManagement.controller;

import com.example.StudentManagement.dto.LoginRequest;
import com.example.StudentManagement.service.StudentSevice;
import com.example.StudentManagement.model.StudentModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
public class StudentController {
    @Autowired
    StudentSevice service;
    @PostMapping("/students/register")
    public String register(@RequestBody StudentModel studentModel){
        return service.register(studentModel);
    }
    @PostMapping("/students/login")
    public String login(@RequestBody LoginRequest loginRequest){
        return service.login(loginRequest);
    }
    @GetMapping("/students")
    public Page<StudentModel> getstudents(@RequestParam int page, @RequestParam int size,@RequestParam(defaultValue = "name") String sortBy,@RequestParam(defaultValue = "asc") String direction){
        return service.getstudents(page,size,sortBy,direction);
    }
    @GetMapping("/search/students")
    public List<StudentModel> searchStudent(@RequestParam String name){
        return service.searchStudents(name);
    }
    @GetMapping("/student/{id}")
    public StudentModel getstudent(@PathVariable  int id){

        return service.getstudent(id);
    }
    @PostMapping("/students/add")
    public StudentModel insertstudent(@RequestBody StudentModel studentModel){
        return service.insertstudent(studentModel);
    }
    @PutMapping("/students/update/{id}")
    public StudentModel updatestudent(@PathVariable int id,@RequestBody StudentModel studentModel){

        return service.updatestudent(id,studentModel);
    }
    @DeleteMapping("/students/delete/{id}")
    public void deletestudent(@PathVariable int id){
        service.deletestudent(id);
    }
}


