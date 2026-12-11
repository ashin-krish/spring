package com.example.reviseprojects.repository;

import com.example.reviseprojects.entity.Courses;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepo extends JpaRepository<Courses,Long> {
}
