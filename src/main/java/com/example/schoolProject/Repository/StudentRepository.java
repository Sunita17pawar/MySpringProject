package com.example.schoolProject.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.schoolProject.Entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

}
