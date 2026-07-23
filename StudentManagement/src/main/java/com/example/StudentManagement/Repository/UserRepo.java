package com.example.StudentManagement.Repository;

import com.example.StudentManagement.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;


public interface UserRepo extends JpaRepository<Users,Integer> {
    Users findByUsername(String username);
}
