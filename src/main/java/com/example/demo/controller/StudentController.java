package com.example.demo.controller;

import com.example.demo.dto.StudentDto;
import com.example.demo.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    @Autowired
    private StudentService studentService;

    @PostMapping("/insert")
    public ResponseEntity<StudentDto> addStudent(@RequestBody StudentDto studentDto) {
        StudentDto savedStudentDto = studentService.addStudent(studentDto);
        return new ResponseEntity<>(savedStudentDto , HttpStatus.OK);
    }

    @GetMapping("/find")
    public ResponseEntity<StudentDto> findStudent(@RequestParam String studentId) {
        StudentDto findStudentDto= studentService.findByStudentId(studentId);
        return new ResponseEntity<>(findStudentDto , HttpStatus.OK);
    }

    @DeleteMapping("/delete")
    public Boolean deleteStudent(@RequestParam String studentId) {
        studentService.deleteByStudentId(studentId);
        return true;
    }

    @PutMapping("/update")
    public ResponseEntity<StudentDto> updateStudent(@RequestBody StudentDto studentDto) {
        StudentDto updatedStudentDto = studentService.updateStudent(studentDto);
        return new ResponseEntity<>(updatedStudentDto, HttpStatus.OK);
    }
}
