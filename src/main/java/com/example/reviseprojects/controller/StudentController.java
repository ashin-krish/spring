package com.example.reviseprojects.controller;

import com.example.reviseprojects.entity.Student;
import com.example.reviseprojects.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/students")
public class StudentController
{
    StudentService studentService;

    StudentController(StudentService studentService)
    {
        this.studentService=studentService;
    }

    @PostMapping("register")
    public ResponseEntity<Student> registerStudent(@RequestBody Student student)
    {
        studentService.registerStudent(student);
        return ResponseEntity.ok(student);
    }
}
