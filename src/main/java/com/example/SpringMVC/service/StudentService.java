package com.example.SpringMVC.service;

import com.example.SpringMVC.Entity.Student;
import com.example.SpringMVC.dto.StudentDto;
import com.example.SpringMVC.repository.StudentRepo;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;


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


    public StudentDto updateStudentById(Long studentId, StudentDto student) {
       boolean isExist= studentRepo.existsById(studentId);
       if(!isExist){
           throw new NoSuchElementException("Student with id: " + studentId + " does not exist");
       }
        Student s1=mapper.map(student,Student.class);

       s1.setId(studentId);

      return mapper.map(studentRepo.save(s1),StudentDto.class);



    }

    public StudentDto deleteStudentById(Long studentId) {
        boolean isExist= studentRepo.existsById(studentId);
        if(!isExist){
            throw new NoSuchElementException("Student with id: " + studentId + " does not exist");
        }
        Student deleted=studentRepo.findById(studentId).get();
        studentRepo.deleteById(studentId);

        return mapper.map(deleted,StudentDto.class);
    }

    public StudentDto partialStudentUpdateById(Long studentId, Map<String, Object> toBeUpdate){
        boolean isExist= studentRepo.existsById(studentId);
        if(!isExist){
            throw new NoSuchElementException("Student with id: " + studentId + " does not exist");
        }

        Student student=studentRepo.findById(studentId).get();
        Class<?> studentClass = student.getClass();
       toBeUpdate.forEach((property,value)->{
           try {
               Field f=studentClass.getDeclaredField(property);
               f.setAccessible(true);
               f.set(student,value);
           } catch (NoSuchFieldException | IllegalAccessException e) {
               throw new RuntimeException(e);
           }
       });

       return mapper.map(studentRepo.save(student),StudentDto.class);
    }
}
