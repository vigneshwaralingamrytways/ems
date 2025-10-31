package com.example.Employee.Management.Exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


public class EmployeeNotFoundException  extends RuntimeException{

	public EmployeeNotFoundException(int id) {
		
		super("Employee not found with this id:"+id);
	}

	
} 
