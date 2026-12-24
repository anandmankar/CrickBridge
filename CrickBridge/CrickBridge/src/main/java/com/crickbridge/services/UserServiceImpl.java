package com.crickbridge.services;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.crickbridge.dtos.requestdtos.ChangePasswordDto;
import com.crickbridge.dtos.requestdtos.LoginRequestDto;
import com.crickbridge.dtos.requestdtos.SignUpRequestDto;
import com.crickbridge.dtos.responsedtos.UserResponseDto;
import com.crickbridge.entities.Role;
import com.crickbridge.entities.Status;
import com.crickbridge.entities.User;
import com.crickbridge.exceptions.customexception.AuthenticationException;
import com.crickbridge.exceptions.customexception.DuplicateResourceException;
import com.crickbridge.exceptions.customexception.ResourceNotFoundException;
import com.crickbridge.repository.UserRepo;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
	
	private final UserRepo userRepo;
	
	private final ModelMapper model;

    private final BCryptPasswordEncoder passwordEncoder;
	
	@Override
	public UserResponseDto signUp(SignUpRequestDto dto) {
		if(userRepo.existsByEmail(dto.getEmail())) {
			throw new DuplicateResourceException("Player already registered with given email");
		}
		if(userRepo.existsByPhone(dto.getPhone())) {
			throw new DuplicateResourceException("Player with given phone number alreday exists");
		}
		if(dto.getRole() == null) {
			dto.setRole(Role.USER);
		}
		
		User user = model.map(dto,User.class);
		user.setStatus(Status.ACTIVE);
		
		user.setPassword(passwordEncoder.encode(dto.getPassword()));
		
		userRepo.save(user);
		
		UserResponseDto urd = model.map(user,UserResponseDto.class);
		return urd;
	}

	@Override
	public String signIn(LoginRequestDto dto) {
		
		
		User user = userRepo.findByEmail(dto.getEmail())
				.orElseThrow(()-> new ResourceNotFoundException("User is not Registered with this Email Id"));
		if(!passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
			throw new AuthenticationException("Invalid Password ! please Enter again");
		}
		
		return "signed in successfully with user Id : "+user.getId();
	}

	@Override
	public UserResponseDto getUserById(Long id) {
		User u = userRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Cannot found the user by given Id"));
		return model.map(u,UserResponseDto.class);
	}

	@Override
	public String changePassword(Long id,ChangePasswordDto dto) {
		User user = userRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("No user found"));
		
		if(!passwordEncoder.matches(dto.getOldPassword(),user.getPassword())) {
			throw new AuthenticationException("Enter old password correctly");
		}
		if(passwordEncoder.matches(dto.getNewPassword(), user.getPassword())) {
			throw new DuplicateResourceException("Old password can't be assigned again");
		}
		user.setPassword(passwordEncoder.encode(dto.getNewPassword()));
		userRepo.save(user);
		return "Password changed successfully";
	}

	@Override
	public List<UserResponseDto> getAllUsers() {
		List<UserResponseDto> users = userRepo.findAll()
		                           .stream()
		                           .map(user->model.map(user,UserResponseDto.class))
		                           .toList();
		
		return users;
	}

}
