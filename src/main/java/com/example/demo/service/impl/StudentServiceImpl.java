package com.example.demo.service.impl;

import com.example.demo.dto.StudentDto;
import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepository;
import com.example.demo.service.StudentService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentServiceImpl implements StudentService {


    @Autowired
    private StudentRepository studentRepository;

    @Override
    public StudentDto addStudent(StudentDto dto) {
        Student student= new Student();
        student.setStudentId(dto.getStudentId());
        student.setStudentName(dto.getStudentName());
        student.setStudentDob(dto.getStudentDob());
        student.setEmailId(dto.getEmailId());

        Student savedStudent = studentRepository.save(student);
        StudentDto savedStudentDto= new StudentDto();
        BeanUtils.copyProperties(savedStudent , savedStudentDto);
        return savedStudentDto;
    }

    @Override
    public StudentDto findByStudentId(String studentId) {
        Student findStudent = studentRepository.findById(studentId).get();
        StudentDto findStudentDto = new StudentDto();
        BeanUtils.copyProperties(findStudent , findStudentDto);
        return findStudentDto;
    }

    @Override
    public void deleteByStudentId(String studentId) {
        studentRepository.deleteById(studentId);
    }

    @Override
    public StudentDto updateStudent(StudentDto dto) {
        Student findStudent = studentRepository.findById(dto.getStudentId()).get();
        if (findStudent == null) {
            throw new RuntimeException("Student not found.");
        }
        findStudent.setStudentName(dto.getStudentName());
        findStudent.setStudentDob(dto.getStudentDob());
        findStudent.setEmailId(dto.getEmailId());
        Student savedStudent = studentRepository.save(findStudent);
        StudentDto updatedStudentDto= new StudentDto();
        BeanUtils.copyProperties(savedStudent , updatedStudentDto);
        return updatedStudentDto;
    }

}
