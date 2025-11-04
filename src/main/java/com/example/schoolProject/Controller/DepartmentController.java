package com.example.schoolProject.Controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.schoolProject.Entity.Department;
import com.example.schoolProject.Service.DepartmentService;

import jakarta.persistence.EntityNotFoundException;

@RestController
@RequestMapping("/dp")

public class DepartmentController {
	

	     private final DepartmentService departmentService;

	     public DepartmentController(DepartmentService departmentService) {
	         this.departmentService = departmentService;
	     }

	     @PostMapping
	     public ResponseEntity<Department> createDepartment(@RequestBody Department department) {
	         Department savedDepartment = departmentService.saveDepartment(department);
	         return ResponseEntity.ok(savedDepartment);
	     }
	     
	     
	     
	     @PutMapping("/{departmentId}")
	     public ResponseEntity<Department> updateDepartment(@PathVariable Long departmentId, 
	                                                        @RequestBody Department departmentDetails) {
	         try {
	             // Renamed method call to reflect the extended functionality
	             Department updatedDepartment = departmentService.updateDepartmentWithStudents(departmentId, departmentDetails);
	             return ResponseEntity.ok(updatedDepartment);
	         } catch (EntityNotFoundException | IllegalArgumentException e) {
	             // Return a 404 for not found, or 400 for bad requests (like missing IDs)
	             return ResponseEntity.badRequest().build(); 
	         }
	 }
	     
	     
	     
	     
	  @GetMapping
	  public List<Department> getAllDepartment(){
		  return departmentService.getAllDepartment();
	  }
	  
	  @GetMapping("/{id}")
	    public ResponseEntity<Department> getDepartmentById(@PathVariable Long id) {
	        try {
	            Department department = departmentService.getDepartmentById(id);
	            return ResponseEntity.ok(department);
	        } catch (EntityNotFoundException e) {
	            return ResponseEntity.notFound().build();
	        }
	    }
	     

	  
	  
	  @DeleteMapping("/{id}")
	  public ResponseEntity<Void> deleteDepartmentById(@PathVariable Long id){
		  try {
			   departmentService.deleteDepartmentById(id);
			   return ResponseEntity.noContent().build();
		  }
		  catch(EntityNotFoundException e) {
			  return ResponseEntity.notFound().build();
		  }
	  }
}
	 
	 
	 

