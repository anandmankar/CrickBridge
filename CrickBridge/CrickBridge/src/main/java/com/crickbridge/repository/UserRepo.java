package com.crickbridge.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crickbridge.entities.User;

public interface UserRepo extends JpaRepository<User, Long> {
	
	boolean existsByEmail(String email);
	
	boolean existsByPhone(String phone);
	
	boolean existsByPassword(String password);

	Optional<User> findByEmail(String email);
}
