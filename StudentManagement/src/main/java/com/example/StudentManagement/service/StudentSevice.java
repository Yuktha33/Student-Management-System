package com.example.StudentManagement.service;

import com.example.StudentManagement.Repository.StudentRepo;
import com.example.StudentManagement.model.StudentModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentSevice {
        @Autowired
        StudentRepo repo;

        public List<StudentModel> getstudents(){
            return repo.findAll();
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
    }


