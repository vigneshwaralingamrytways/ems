package com.example.Employee.Management.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.Employee.Management.Entity.UserEntity;
import com.example.Employee.Management.Repository.UserRepo;

@RestController
public class AuthController {

  @Autowired
  UserRepo ur;
  @Autowired
  PasswordEncoder pe;
  
  
  public AuthController(UserRepo ur,PasswordEncoder pe) {
    this.ur=ur;
    this.pe=pe;
  }
  @PostMapping("/signup")
  public String signup(@RequestBody UserEntity ue) {
    ue.setPassword(pe.encode(ue.getPassword()));
   
    if(ue.getRole()==null|| ue.getRole().isBlank()) {
    	ue.setRole("USER");
    }
    ur.save(ue);
    return "user registered succusfully";
  }
  @GetMapping("/getalluser")
  public List<UserEntity> listallUsers() {
	  
	  
	  
	 return  ur.findByRole("USER");
  }
}