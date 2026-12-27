package com.crickbridge.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crickbridge.entities.User;

public interface UserRepo extends JpaRepository<User, Long> {
	
	boolean existsByEmail(String email);
	
	boolean existsByPhone(String phone);

	Optional<User> findByEmail(String email);
	
	boolean existsByEmailAndIdNot(String email, Long id);

	boolean existsByPhoneAndIdNot(String phone, Long id);
}
