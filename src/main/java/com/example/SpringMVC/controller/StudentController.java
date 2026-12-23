package com.example.SpringMVC.controller;

import com.example.SpringMVC.dto.StudentDto;
import com.example.SpringMVC.utils.StudentAgeComparator;
import com.example.SpringMVC.utils.StudentIdComparator;
import com.example.SpringMVC.utils.StudentNameComparator;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @GetMapping
    public StudentDto getStudent() {
        return new StudentDto(1l,"ABC",23,"ABC@1gmail.com","Nowehere","12345679","Malw");
    }

    @GetMapping("/{studentId}")
    public StudentDto getStudent(@PathVariable Long studentId) {
        return new StudentDto(studentId,"ABC",23,"ABC@1gmail.com","Nowehere","12345679","Malw");
    }

    @GetMapping("/filter")
    public StudentDto getStudent(@RequestParam(required = false) Long studentId,
                                @RequestParam(required = false) String name) {
        return new StudentDto(studentId,name,23,"ABC@1gmail.com","Nowehere","12345679","Malw");
    }

    @GetMapping("/sort")
    public List<StudentDto> getStudent(@RequestParam(required = false) String sortType) {
        List<StudentDto> list = new ArrayList<>();
        list.add(new StudentDto(13l,"Munni",23,"ABC@1gmail.com","Nowehere","12345679","Malw"));
        list.add(new StudentDto(1l,"Sheela",21,"ABC@1gmail.com","Nowehere","12345679","Malw"));
        list.add(new StudentDto(23l,"Gulrez",27,"ABC@1gmail.com","Nowehere","12345679","Malw"));
        list.add(new StudentDto(33l,"Babita",29,"ABC@1gmail.com","Nowehere","12345679","Malw"));
        list.add(new StudentDto(3l,"Atharva",23,"ABC@1gmail.com","Nowehere","12345679","Malw"));
        list.add(new StudentDto(43l,"Tukaram",20,"ABC@1gmail.com","Nowehere","12345679","Malw"));
        if(sortType!=null) {
            if (sortType.equals("id")) {
                Collections.sort(list, new StudentIdComparator());
            } else if (sortType.equals("name")) {
                Collections.sort(list, new StudentNameComparator());
            } else if (sortType.equals("age")) {
                Collections.sort(list, new StudentAgeComparator());
            }
        }
    return list;
    }

    @PostMapping
    public StudentDto addStudent(@RequestBody StudentDto studentDto) {
        return studentDto;
    }

    @PutMapping
    public String updateStudent() {
        return "Student updated";
    }

    @DeleteMapping
    public String deleteStudent() {
        return "Student deleted";
    }


}
