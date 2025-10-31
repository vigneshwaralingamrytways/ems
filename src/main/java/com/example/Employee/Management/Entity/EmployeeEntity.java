package com.example.Employee.Management.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeEntity {
@Id
	int Emp_id;	
	String name;
	String Emp_Dep;
	int Salary;
	int Experience;
	
	
}
