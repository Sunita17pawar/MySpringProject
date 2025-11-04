package com.example.schoolProject.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.schoolProject.Entity.Department;
import com.example.schoolProject.Entity.Student;
import com.example.schoolProject.Repository.DepartmentRepository;
import com.example.schoolProject.Repository.StudentRepository;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

@Service
public class DepartmentService {
	
            private final StudentRepository studentRepository;
	        private final DepartmentRepository departmentRepository;

	        public DepartmentService(DepartmentRepository departmentRepository,StudentRepository studentRepository) {
	            this.departmentRepository = departmentRepository;
	            this.studentRepository=studentRepository;
	        }

	        public Department saveDepartment(Department department) {
	            return departmentRepository.save(department);
	        }
	        
	        
	        
	        @Transactional
		    public Department updateDepartment(Long departmentId, Department departmentDetails) {
		        
		       
		        Department existingDepartment = departmentRepository.findById(departmentId)
		            .orElseThrow(() -> new EntityNotFoundException("Department not found with ID: " + departmentId));

		       
		        if (departmentDetails.getName() != null && !departmentDetails.getName().trim().isEmpty()) {
		            existingDepartment.setName(departmentDetails.getName());
		        } else {
		             
		             throw new IllegalArgumentException("Department name cannot be empty.");
		        }
		        
		       
		        return departmentRepository.save(existingDepartment);
		    }
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        @Transactional
	        public Department updateDepartmentWithStudents(Long departmentId, Department departmentDetails) {
	            
	            // 1. Retrieve the existing Department
	            Department existingDepartment = departmentRepository.findById(departmentId)
	                .orElseThrow(() -> new EntityNotFoundException("Department not found with ID: " + departmentId));

	            // 2. Update Department Details (e.g., Name)
	            if (departmentDetails.getName() != null && !departmentDetails.getName().trim().isEmpty()) {
	                existingDepartment.setName(departmentDetails.getName());
	            }

	            // 3. Update Associated Students
	            // Check if the client included a list of students to update
	            if (departmentDetails.getStudents() != null && !departmentDetails.getStudents().isEmpty()) {
	                
	                for (Student updatedStudent : departmentDetails.getStudents()) {
	                    
	                    // CRITICAL CHECK: The incoming Student must have an ID to be updated
	                    if (updatedStudent.getId() == null) {
	                        throw new IllegalArgumentException("Cannot update student without an ID.");
	                    }
	                    
	                    // 3a. Find the Student to ensure it exists and belongs to this department
	                    Student existingStudent = studentRepository.findById(updatedStudent.getId())
	                        .orElseThrow(() -> new EntityNotFoundException("Student not found with ID: " + updatedStudent.getId()));

	                    // Business Rule Check: Ensure the student belongs to the department being updated
	                    if (!existingStudent.getDepartment().getId().equals(departmentId)) {
	                        throw new IllegalArgumentException("Student ID " + existingStudent.getId() + 
	                                                           " does not belong to Department ID " + departmentId);
	                    }

	                    // 3b. Apply Student updates (e.g., name and age)
	                    if (updatedStudent.getName() != null) {
	                        existingStudent.setName(updatedStudent.getName());
	                    }
	                   
	                    
	                    // NOTE: We don't need to explicitly call studentRepository.save(existingStudent) 
	                    // IF CascadeType.ALL or CascadeType.MERGE is set on the @OneToMany mapping 
	                    // AND the collection is managed correctly.
	                    // However, for explicit control and clarity, we'll let the persistence context handle it 
	                    // when saving the Department, or explicitly save the student if needed.
	                    // To be safe and explicit:
	                    studentRepository.save(existingStudent);
	                }
	            }
	            
	            // 4. Save the Department (which may cascade updates/merges if configured)
	            return departmentRepository.save(existingDepartment);
	        }
	        
	        
	        
	        public List<Department> getAllDepartment(){
	        	return departmentRepository.findAll();
	        }

			public Department getDepartmentById(Long id) {
				
				return  departmentRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Department not found with ID: " + id));
			}
			
			
            @Transactional
			public void deleteDepartmentById(Long id) {
				// TODO Auto-generated method stub
				if(!departmentRepository.existsById(id)) {
					throw new EntityNotFoundException("department not found :"+ id);
				}
				 departmentRepository.deleteById(id);
			}
	    }

	   
	


