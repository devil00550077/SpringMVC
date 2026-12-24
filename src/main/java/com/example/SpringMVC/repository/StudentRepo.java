package com.example.SpringMVC.repository;

import com.example.SpringMVC.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepo extends JpaRepository<Student,Long> {


    public List<Student> findByName(String name);
}
