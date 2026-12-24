package com.crickbridge.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.crickbridge.dtos.requestdtos.ChangePasswordDto;
import com.crickbridge.dtos.requestdtos.LoginRequestDto;
import com.crickbridge.dtos.requestdtos.SignUpRequestDto;
import com.crickbridge.dtos.responsedtos.UserResponseDto;
import com.crickbridge.services.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;



@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {
	private final UserService userService;
	
	@PostMapping("/signUp")
	public ResponseEntity<UserResponseDto> signUp(@RequestBody @Validated SignUpRequestDto dto) {
		
		
		return ResponseEntity.status(HttpStatus.CREATED).body(userService.signUp(dto));
	}
	
	@PostMapping("/signIn")
	public ResponseEntity<?> signIn(@Valid @RequestBody LoginRequestDto dto) {
		//TODO: process POST request
		
		return ResponseEntity.status(HttpStatus.OK).body(userService.signIn(dto));
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<UserResponseDto> getUserById(@PathVariable Long id) {
		return ResponseEntity.ok(userService.getUserById(id));
	}
	
	@PatchMapping("/{id}/change-password")
	public ResponseEntity<String> changePassword(@PathVariable Long id,@Valid @RequestBody ChangePasswordDto dto){
		return ResponseEntity.ok(userService.changePassword(id, dto));
	}
	
	@GetMapping("/all")
	public ResponseEntity<List<UserResponseDto>> getAllUsers(){
		return ResponseEntity.ok(userService.getAllUsers());
	}
}
