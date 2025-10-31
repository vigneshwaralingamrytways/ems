package com.example.Employee.Management.Service;
import com.example.Employee.Management.Exception.EmployeeNotFoundException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.Employee.Management.Entity.EmployeeEntity;
import com.example.Employee.Management.Repository.EmployeeRepo;

import ch.qos.logback.classic.Logger;

@Service
public class EmployeeService {
@Autowired
	private EmployeeRepo  employeerepo;
public List<EmployeeEntity> getEmployee() {

	List<EmployeeEntity> list= new ArrayList<>();
	//list.add(new EmployeeEntity(1,"vignesh","devoloper",10000,0));
	return employeerepo.findAll();
	//return list;
}
public Page<EmployeeEntity> getpagination(int page , int size,String dir,String bysort) {
	
	Sort sort=dir.trim().equalsIgnoreCase("desc")?	Sort.by(bysort).descending():Sort.by(bysort).ascending();
	Pageable pa=PageRequest.of(page, size,sort);
	return employeerepo.findAll(pa);}	
public EmployeeEntity getEmpById(int id) {
	
return 	employeerepo.findById(id).orElseThrow(()-> new EmployeeNotFoundException(id));
}

public  EmployeeEntity createEmployee(EmployeeEntity emp) {
	
	return employeerepo.save(emp);
}

public String  welcome() {
	return "welcome to rytways";
}

public void dltEmpAll() {
	employeerepo.deleteAll();
}
public void dltEmpById(int id) {
	EmployeeEntity emp=	employeerepo.findById(id).orElseThrow(()-> new EmployeeNotFoundException(id));

	
	employeerepo.delete(emp);
}
public String getEmpDetails(int id) {
	EmployeeEntity emp=	employeerepo.findById(id).orElseThrow(()-> new EmployeeNotFoundException(id));

String name=emp.getName();
	String role=emp.getEmp_Dep();
	LocalDate today=LocalDate.now();
	//employeerepo.g
	return "name: "+name+" | role: "+role+" | "+today;
}

public EmployeeEntity updatebyid(int id,EmployeeEntity ne) {
	EmployeeEntity old=employeerepo.findById(id).orElseThrow(()-> new EmployeeNotFoundException(id));
	
	old.setEmp_Dep(ne.getEmp_Dep());
	old.setName(ne.getName());
	old.setExperience(ne.getExperience());
	old.setSalary(ne.getSalary());
	return employeerepo.save(old);
}

public EmployeeEntity patch(int id, int  sal) {
	 EmployeeEntity emp=employeerepo.findById(id).orElseThrow(()-> new EmployeeNotFoundException(id));
	 emp.setSalary(sal);
	 return employeerepo.save(emp);
}
public int salbyZero(int id) {
	 EmployeeEntity emp=employeerepo.findById(id).orElseThrow(()-> new EmployeeNotFoundException(id));
//	(emp.getSalary())/0;
//	 int sal=
	 
	 return emp.getSalary();
}
}
