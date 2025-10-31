package com.example.Employee.Management.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.Employee.Management.Entity.EmployeeEntity;
import com.example.Employee.Management.Service.EmployeeService;

import lombok.extern.slf4j.Slf4j;

@RestController
@Slf4j
@RequestMapping("/emp")
public class EmployeeController {
@Autowired
	private EmployeeService es;
//get all emp

@GetMapping("/getall")
public Page<EmployeeEntity> getall(@RequestParam(defaultValue="0")  int page ,@RequestParam(defaultValue="5") int size,@RequestParam(defaultValue="asc") String direction,@RequestParam(defaultValue="name")String bysort) {
	return es.getpagination(page, size,direction,bysort);
}


@PatchMapping("changesal/{id}/{sal}")
public EmployeeEntity chnagesal(@RequestParam int id,@RequestParam int sal) {
	
	
	return es.patch(id,sal);
}


@GetMapping("getemployee")
public List<EmployeeEntity> getAllEmployee() {
	//employeeservice.g//
	log.info("get all the employess in the databse");
	log.error("just demo");
	 List<EmployeeEntity> le= es.getEmployee();
	return le;
	
}
//welcome
@GetMapping("welcome")
public String welcome() {
	
	log.info("welcome msg "); 
	return es.welcome();
}
//create a emp
@PostMapping("create")
public void createEmp(@RequestBody EmployeeEntity emp) {
	log.info("emp will created ");
	es.createEmployee(emp);
	
}
//dlt by id
@DeleteMapping("{id}")
public void dltEmpById(@PathVariable int id) {
	log.warn("the employee detaile will be deleted ");
	es.dltEmpById(id);
}
//dlt emp all
@DeleteMapping("deleteall")
public void dltEmpAll() {
	es.dltEmpAll();
}

//get empl by id
@GetMapping("{id}")
public EmployeeEntity getEmpById(@PathVariable int id) {
	return es.getEmpById(id);
	
}

//get emp details by id
@GetMapping("get/{id}")
public String get(@PathVariable int id ) {
	
	return es.getEmpDetails(id);
	
	//return "";
	
}
//update by id
@PutMapping("{id}")
public void updateByid(@PathVariable int id,@RequestBody  EmployeeEntity emp) {
	es.updatebyid(id, emp);
	
}
//arithemtiec 
@GetMapping("sal")
public int  salByZero() {
	int sal=es.salbyZero(34);
	return  sal/0;
}


}