package com.example.Employee.Management.Service;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.Employee.Management.Entity.UserEntity;
import com.example.Employee.Management.Repository.UserRepo;

@Service
public class UserService implements UserDetailsService {

  
  UserRepo ur;
  public  UserService(UserRepo ur) {
    this.ur=ur;
  }
  
  public UserDetails loadUserByUsername( String username) throws UsernameNotFoundException {
    UserEntity u=ur.findByUsername(username).orElseThrow(()-> new UsernameNotFoundException("user not founded with this username:"+username));
    return User.withUsername(u.getUsername()).password(u.getPassword()).roles(u.getRole()).build();
  }
}