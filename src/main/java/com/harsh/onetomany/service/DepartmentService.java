package com.harsh.onetomany.service;

import com.harsh.onetomany.entity.Department;
import com.harsh.onetomany.entity.Employee;
import com.harsh.onetomany.repository.DepartmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {
    private  final DepartmentRepository departmentRepository;
    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    public Department saveDepartment(Department department) {
//        if(department.getEmployees() != null) {
//            for (Employee employee : department.getEmployees()) {
//                employee.setDepartment(department);
//            }
//        }
        return departmentRepository.save(department);
    }


    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }


    public Department getDepartmentById(Long id) {
        return departmentRepository.findById(id).orElseThrow(() -> new RuntimeException("Department not found"));
    }


    public void deleteDepartment(Long id) {
        departmentRepository.deleteById(id);
    }

    public void removeEmployee(Long departmentId) {
        Department dept = departmentRepository.findById(departmentId).orElseThrow(() -> new RuntimeException("Department not found"));

        dept.getEmployees().remove(0);
        departmentRepository.save(dept);
    }


}
