package com.example.SpringMVC.service;

import com.example.SpringMVC.Entity.Student;
import com.example.SpringMVC.dto.StudentDto;
import com.example.SpringMVC.repository.StudentRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {

    public final StudentRepo studentRepo;


    public Student addStudent(Student student) {
        return studentRepo.save(student);
    }



    public List<Student> getAllStudents() {
        List<Student> students = studentRepo.findAll();
        return students;
    }

    public Student getStudentById(Long id) {
        return studentRepo.findById(id).orElse(null);
    }



}
