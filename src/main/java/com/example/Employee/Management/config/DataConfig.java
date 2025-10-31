package com.example.Employee.Management.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.Employee.Management.Entity.UserEntity;
import com.example.Employee.Management.Repository.UserRepo;

@Configuration
public class DataConfig {

	@Bean
	public CommandLineRunner initialuser(UserRepo ur, PasswordEncoder pe) {
		return ar -> {
			 if(ur.count()==0 || ur.countByRole("ADMIN")==0) {
			    	UserEntity user=new UserEntity();
			    	user.setRole("ADMIN");
			    	user.setUsername("admin");
			    	user.setPassword(pe.encode("123"));
			    	ur.save(user);
			    	System.out.println();
			    }
		};
	}
}
