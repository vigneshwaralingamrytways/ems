package com.example.Employee.Management.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Employee.Management.Entity.UserEntity;

public interface UserRepo extends JpaRepository<UserEntity,Integer> {
Optional<UserEntity> findByUsername(String username);
long countByRole(String role);
List<UserEntity> findByRole(String role);
}
