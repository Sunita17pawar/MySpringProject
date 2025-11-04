package com.example.schoolProject.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.schoolProject.Entity.Department;
import com.example.schoolProject.Entity.Student;
import com.example.schoolProject.Repository.DepartmentRepository;
import com.example.schoolProject.Repository.StudentRepository;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
@Service
public class StudentService {

	 private final StudentRepository studentRepository;
	 private final DepartmentRepository departmentRepository;
	 
	 public StudentService(StudentRepository studentRepository, DepartmentRepository departmentRepository) {
		 this.studentRepository=studentRepository;
		 this.departmentRepository=departmentRepository;
	 }
	 
	 @Transactional
	 public Student enrollStudent(Student student,Long departmentId) {
		 Department department = departmentRepository.findById(departmentId).orElseThrow(()-> new EntityNotFoundException("department not found"));
		 
//		 if (student.getAge() == null) {
//             throw new IllegalArgumentException("Student age must be provided.");
//        }
		 
		 student.setDepartment(department);
		 return studentRepository.save(student);
	 }

	 public List<Student> getAllStudent() {
		
		return studentRepository.findAll();
	 }

	 public Student getStudentById(Long id) {
		return studentRepository.findById(id).orElseThrow(()->new EntityNotFoundException("student not found by id "+ id));
	 }
     @Transactional
	 public void deleteStudentById(Long id) {
		if(!studentRepository.existsById(id)) {
			throw new EntityNotFoundException();
		}
		
		studentRepository.deleteById(id);
	 }

	
	
	 
	 
	
}
