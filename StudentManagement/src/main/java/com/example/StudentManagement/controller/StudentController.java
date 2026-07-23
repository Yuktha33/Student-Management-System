package com.example.StudentManagement.controller;

import com.example.StudentManagement.service.StudentSevice;
import com.example.StudentManagement.model.StudentModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {
    @Autowired
    StudentSevice service;
    @GetMapping("/students")
    public List<StudentModel> getstudents(){
        return service.getstudents();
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


