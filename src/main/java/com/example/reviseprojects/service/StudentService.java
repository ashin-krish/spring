package com.example.reviseprojects.service;

import com.example.reviseprojects.entity.Student;
import com.example.reviseprojects.repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentService
{
    StudentRepository studentRepository;

    StudentService(StudentRepository studentRepository)
    {
        this.studentRepository=studentRepository;
    }

    public Student registerStudent(Student student)
    {
       return studentRepository.save(student);
    }
}
