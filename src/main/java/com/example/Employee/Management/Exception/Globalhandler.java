package com.example.Employee.Management.Exception;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
@ControllerAdvice
public class Globalhandler {
	@ExceptionHandler(EmployeeNotFoundException.class)
	public ResponseEntity<ErrorResponseStructure> handleENFE(EmployeeNotFoundException e) {
		ErrorResponseStructure ers =new ErrorResponseStructure();
		ers.setError("employee not foubded "+"at "+LocalDateTime.now());
		ers.setStatuscode(500);
		ers.setData(e.getMessage());
		return ResponseEntity.status(404).body(ers);
	}
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorResponseStructure> handle(Exception e) {
		ErrorResponseStructure ers =new ErrorResponseStructure();
		ers.setError("something happens!!! ");
		ers.setStatuscode(500);
		ers.setData(e.getMessage());
		return ResponseEntity.status(404).body(ers);
	}
	@ExceptionHandler(ArithmeticException.class)
	public ResponseEntity<ErrorResponseStructure> handlearithmetic(ArithmeticException e) {
		ErrorResponseStructure ers =new ErrorResponseStructure();
		ers.setError("cant divide by zero  ");
		ers.setStatuscode(500);
		ers.setData(e.getMessage());
		return ResponseEntity.status(404).body(ers);
	}
}
