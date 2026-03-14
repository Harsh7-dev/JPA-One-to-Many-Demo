package com.harsh.onetomany.controller;
import com.harsh.onetomany.entity.Department;
import com.harsh.onetomany.service.DepartmentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/departments")
public class DepartmentController {

    final DepartmentService departmentService;
    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @PostMapping
    public Department createDepartment(@RequestBody Department department) {
        return departmentService.saveDepartment(department);
    }

    // Get all departments
    @GetMapping
    public List<Department> getAllDepartments() {
        return departmentService.getAllDepartments();
    }

    // Get department by id
    @GetMapping("/{id}")
    public Department getDepartment(@PathVariable Long id) {
        return departmentService.getDepartmentById(id);
    }

    // Delete department
//    @DeleteMapping("/{id}")
//    public void deleteDepartment(@PathVariable Long id) {
//        departmentService.deleteDepartment(id);
//    }

    @DeleteMapping("/{id}")
    public void removeEmployee(@PathVariable Long id) {
       departmentService.removeEmployee(id);
    }
}
