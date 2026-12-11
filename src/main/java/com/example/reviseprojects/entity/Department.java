package com.example.reviseprojects.entity;


import jakarta.persistence.*;

import java.util.List;

@Entity
public class Department
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    String name;
    String location;

    @OneToMany(mappedBy = "department",cascade = CascadeType.PERSIST)
    private List<Courses> courses;


    public void addCourse(Courses course) {
        courses.add(course);
        course.setDepartment(this);
    }


}
