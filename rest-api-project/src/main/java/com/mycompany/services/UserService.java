package com.mycompany.services;

import java.util.List;
import java.util.Optional;

import com.mycompany.entities.User;

public interface UserService {

	//method for insert user details
	public User createUser(User user);
	
	//method for find all users 
	public List<User> getAllUsers();
	
	//Get a user details by id
	public Optional<User> getUser(Integer id);
	
	//Update user details
	public User updateUser(int id, User user);
	
	//delete user
	public void deleteUser(int id);
	
}
