package com.mycompany.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mycompany.entities.User;

public interface UserRepository extends JpaRepository<User, Integer>{

	 
}
