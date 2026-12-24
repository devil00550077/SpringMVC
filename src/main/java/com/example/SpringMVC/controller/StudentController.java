package com.example.SpringMVC.controller;

import com.example.SpringMVC.Entity.Student;
import com.example.SpringMVC.dto.StudentDto;
import com.example.SpringMVC.service.StudentService;
import com.example.SpringMVC.utils.StudentAgeComparator;
import com.example.SpringMVC.utils.StudentIdComparator;
import com.example.SpringMVC.utils.StudentNameComparator;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentController {

    public final StudentService studentService;

    @GetMapping
    public List<Student> getStudent() {

        return studentService.getAllStudents();
    }

    @GetMapping("/{studentId}")
    public Student getStudent(@PathVariable Long studentId) {
        return studentService.getStudentById(studentId);
    }


        @PostMapping
        public Student addStudent (@RequestBody Student student){

            return studentService.addStudent(student);
        }



    }

