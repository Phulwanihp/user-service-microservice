package com.lcwd.user.service.UserService.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lcwd.user.service.UserService.Entities.User;

public interface UserRepository extends JpaRepository<User, String>{

	// We can implement any custom Methods or Queries
}
