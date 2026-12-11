package com.example.reviseprojects.service;

import com.example.reviseprojects.entity.Department;
import com.example.reviseprojects.repository.DepartmentRepo;
import org.springframework.stereotype.Service;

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
        return departmentRepo.save(department);
    }
}
