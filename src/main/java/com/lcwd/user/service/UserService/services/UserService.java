package com.lcwd.user.service.UserService.services;

import java.util.List;

import com.lcwd.user.service.UserService.Entities.User;

public interface UserService {

     User saveUser(User user);
       
	 List<User> getAllUser();
	
	User getUser(String userId);
	   // Update an existing user
    User updateUser(String userId, User user);

    // Delete a user by userId
    boolean deleteUser(String userId);
}
