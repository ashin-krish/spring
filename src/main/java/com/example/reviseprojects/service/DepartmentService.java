package com.example.reviseprojects.service;

import com.example.reviseprojects.entity.Courses;
import com.example.reviseprojects.entity.Department;
import com.example.reviseprojects.repository.DepartmentRepo;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class DepartmentService
{
    DepartmentRepo departmentRepo;

    DepartmentService(DepartmentRepo departmentRepo)
    {
        this.departmentRepo=departmentRepo;
    }

    public Department saveDepartment(Department department)
    {
        for (Courses courses : department.getCourses())
        {
            courses.setDepartment(department);
        }
        return departmentRepo.save(department);
    }

    public Department findDeptById(Long id)
    {
        Department department = departmentRepo.findById(id).orElseThrow(() -> new RuntimeException("No such element"));

        return department;
    }




}
