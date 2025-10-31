package com.example.Employee.Management.Exception;


import lombok.Data;

@Data
public class ErrorResponseStructure {

	int statuscode;
	Object data;
	Object error;
	
	
	
}
