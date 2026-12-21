package com.example.SpringMVC.utils;

import com.example.SpringMVC.dto.StudentDto;

import java.util.Comparator;

public class StudentNameComparator implements Comparator<StudentDto> {

    @Override
    public int compare(StudentDto o1, StudentDto o2) {
        return o1.getName().compareTo(o2.getName());
    }
}
