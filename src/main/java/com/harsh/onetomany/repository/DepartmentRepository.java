package com.harsh.onetomany.repository;

import com.harsh.onetomany.entity.Department;
import com.harsh.onetomany.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}
