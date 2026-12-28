package com.example.SpringMVC.service;

import com.example.SpringMVC.Entity.Student;
import com.example.SpringMVC.dto.StudentDto;
import com.example.SpringMVC.repository.StudentRepo;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StudentService {

    public final StudentRepo studentRepo;
    public final ModelMapper mapper;

    public StudentDto addStudent(StudentDto studentDto) {
        Student  student=mapper.map(studentDto, Student.class);
      Student addedStudent=studentRepo.save(student);
      return mapper.map(addedStudent,StudentDto.class);
    }



    public List<StudentDto> getAllStudents() {
        List<Student> students = studentRepo.findAll();
        List<StudentDto> studentDtos=new ArrayList<>();
        for(Student student:students){
            studentDtos.add(mapper.map(student,StudentDto.class));
        }
        return studentDtos;
    }

    public StudentDto getStudentById(Long id) {
       Student s= studentRepo.findById(id).orElse(null);
       return mapper.map(s, StudentDto.class);

    }



}
