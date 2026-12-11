package com.example.reviseprojects.controller;

import com.example.reviseprojects.entity.Department;
import com.example.reviseprojects.service.DepartmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dept")
public class DepartmentController
{
    DepartmentService departmentService;

    DepartmentController(DepartmentService departmentService)
    {
        this.departmentService=departmentService;
    }

    @PostMapping("/save")
    public ResponseEntity<Department> saveDepartment(@RequestBody Department department)
    {
        Department savedDept = departmentService.saveDepartment(department);

        return ResponseEntity.ok(savedDept);

    }

    @GetMapping("/getById/{id}")
    public ResponseEntity<Department> getDeptById(@PathVariable Long id)
    {
        Department department = departmentService.findDeptById(id);

        return ResponseEntity.ok(department);
    }

}
