package com.example.StudentManagement.Repository;

import com.example.StudentManagement.model.StudentModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepo extends JpaRepository<StudentModel,Integer> {
    StudentModel findByName(String name) ;
    List<StudentModel> findByNameContainingIgnoreCase(String name);
}
