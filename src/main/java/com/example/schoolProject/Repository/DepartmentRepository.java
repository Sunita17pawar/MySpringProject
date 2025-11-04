package com.example.schoolProject.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.schoolProject.Entity.Department;

public interface DepartmentRepository  extends JpaRepository<Department, Long>{

}
