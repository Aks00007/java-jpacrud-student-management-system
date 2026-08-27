package com.example.demo.service;

import com.example.demo.dto.StudentDto;

public interface StudentService {
    StudentDto addStudent(StudentDto dto);

    StudentDto findByStudentId(String studentId);

    void deleteByStudentId(String studentId);

    StudentDto updateStudent(StudentDto dto);
}
