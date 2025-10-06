package com.mycompany.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mycompany.entities.User;
import com.mycompany.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserRepository userRepository;
	
	@Override
	public User createUser(User user) {
		
		return userRepository.save(user);
	}

	@Override
	public List<User> getAllUsers() {
		return userRepository.findAll();
	}
	
	@Override
	public Optional<User> getUser(Integer id) {
		return userRepository.findById(id);
		
	}
	@Override
	public User updateUser(int id, User newUser) {
		
		User userData = userRepository.findById(id).orElse(null);
		if(userData != null) {
			return userRepository.save(newUser);
		}
		else {
			 throw new RuntimeException("User not found with id :"+id);
			 
		}
		 
	}

	@Override
	public void deleteUser(int id) {
		userRepository.deleteById(id);
		
	}

}
