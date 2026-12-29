package com.example.SpringMVC.controller;


import com.example.SpringMVC.dto.StudentDto;
import com.example.SpringMVC.service.StudentService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;


import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentController {

    public final StudentService studentService;

    @GetMapping
    public List<StudentDto> getStudent() {

        return studentService.getAllStudents();
    }

    @GetMapping("/{studentId}")
    public StudentDto getStudentById(@PathVariable Long studentId) {
        return studentService.getStudentById(studentId);
    }


    @PostMapping
    public StudentDto addStudent (@RequestBody StudentDto student){

        return studentService.addStudent(student);
    }


    @PutMapping("/{studentId}")
    public StudentDto updateStudentById (@PathVariable Long studentId,
                                         @RequestBody StudentDto student){

        return studentService.updateStudentById(studentId,student);

    }

    @DeleteMapping("/{studentId}")
    public StudentDto deleteStudentById (@PathVariable Long studentId){
        return studentService.deleteStudentById(studentId);
    }

    @PatchMapping("/{studentId}")
    public StudentDto partialStudentUpdateById (@PathVariable Long studentId,@RequestBody Map<String,Object> toBeUpdate){
        return studentService.partialStudentUpdateById(studentId,toBeUpdate);
    }

    }

