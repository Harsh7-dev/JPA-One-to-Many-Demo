package com.harsh.onetomany.entity;


import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity

@Table(name = "employee")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String role;

//    @ManyToOne
//    @JoinColumn(name = "department_id")
//    @JsonBackReference
//    private Department department;
//
//    public Department getDepartment() {
//        return department;
//    }
//    public void setDepartment(Department department) {
//        this.department = department;
//    }

    public Employee() {}
    public Employee(Long id, String name, String role) {
        this.id = id;
        this.name = name;
    }
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }
    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setId(Long id) {
        this.id = id;
    }
}
