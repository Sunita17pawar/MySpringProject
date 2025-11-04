package com.example.schoolProject.Controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.schoolProject.Entity.Student;
import com.example.schoolProject.Service.StudentService;

import jakarta.persistence.EntityNotFoundException;

@RestController
@RequestMapping("/st")
public class StudentController {

	
	
	

	    @Autowired
	    private StudentService studentService;

	    
	    @PostMapping("/dp/{departmentId}") 
	    public ResponseEntity<Student> createStudent(
	        @PathVariable Long departmentId, 
	        @RequestBody Student student) { 
	        
	        
	        Student enrolledStudent = studentService.enrollStudent(student, departmentId);
	        return new ResponseEntity<>(enrolledStudent, HttpStatus.CREATED);
	    }
	    
	    
	    @GetMapping
	    public List<Student> getAllStudent(){
	    	return studentService.getAllStudent();
	    }
	    
	    @GetMapping("/{id}")
	   public ResponseEntity<Student> getStudentById(@PathVariable Long id){
	    	try {
	    		Student student = studentService.getStudentById(id);
		    	return ResponseEntity.ok(student);
	    	}
	    	catch(EntityNotFoundException e) {
	    		return ResponseEntity.noContent().build();
	    	}
	    }
	    
	    
	    
	    @DeleteMapping("/{id}")
	    public ResponseEntity<Void> deleteStudentById(@PathVariable Long id){
	    	try {
	    		studentService.deleteStudentById(id);
	    		return ResponseEntity.noContent().build();
	    	}
	    	catch(EntityNotFoundException e) {
	    		return ResponseEntity.notFound().build();
	    	}
	    }
	}

