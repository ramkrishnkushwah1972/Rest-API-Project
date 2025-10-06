package com.mycompany.controller;

import java.util.List;
import java.util.Optional;
import com.mycompany.services.UserServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.mycompany.entities.User;
import com.mycompany.repository.UserRepository;
import com.mycompany.services.UserService;

@RestController
public class MyController {

    private final UserServiceImpl userServiceImpl;

    private final UserRepository userRepository;

	@Autowired
	private UserService userService;


    MyController(UserRepository userRepository, UserServiceImpl userServiceImpl) {
        this.userRepository = userRepository;
        this.userServiceImpl = userServiceImpl;
    }

	
	//handler method for creating users
	@PostMapping("/user")
	public User addUserDetails(@RequestBody User user) 
	{
		 
		return userService.createUser(user); 
	}
	
	//Hander for get all users
	@GetMapping("/users")
	public List<User> getAllUsers(){
		
		return userService.getAllUsers();
	}
	//Hander for get all users
		@GetMapping("/user/{id}")
		public ResponseEntity<User> getUser(@PathVariable Integer id){
			
			User user = userService.getUser(id).orElse(null);
			
			if(user !=null) {
				return ResponseEntity.ok().body(user);
			}
			else {
				return ResponseEntity.notFound().build();
			}
		
		}
		//Hander for get all users
		@PutMapping("/user/{id}")
		public ResponseEntity<User> updateUser(@PathVariable int id,@RequestBody User user) {
			User updatedUser = userService.updateUser(id, user);
			if(updatedUser != null ) {
				return ResponseEntity.ok(updatedUser);
			}
			else {
				return ResponseEntity.notFound().build();
			}
		}
		
		//Hander for get all users
		@DeleteMapping("/user/{id}")
		public ResponseEntity<Void> deleteUser(@PathVariable int id){
			userService.deleteUser(id);
			
			return ResponseEntity.noContent().build();
		}
}
