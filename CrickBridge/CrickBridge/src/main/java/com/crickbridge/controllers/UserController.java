package com.crickbridge.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.crickbridge.dtos.requestdtos.ChangePasswordDto;
import com.crickbridge.dtos.requestdtos.LoginRequestDto;
import com.crickbridge.dtos.requestdtos.SignUpRequestDto;
import com.crickbridge.dtos.requestdtos.UpdateUserDto;
import com.crickbridge.dtos.requestdtos.UpdateUserRoleDto;
import com.crickbridge.dtos.responsedtos.UserResponseDto;
import com.crickbridge.entities.Status;
import com.crickbridge.services.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;



@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {
	private final UserService userService;
	
	@PostMapping("/signUp")
	public ResponseEntity<UserResponseDto> signUp(@RequestBody @Valid SignUpRequestDto dto) {
		
		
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
	
	@PutMapping("/{id}")
	public ResponseEntity<UserResponseDto> updateUser(@PathVariable Long id,@Valid @RequestBody UpdateUserDto dto) {
		return ResponseEntity.ok(userService.updateUser(id, dto));
	}
	
	@PatchMapping("/{id}/status")
	public ResponseEntity<UserResponseDto> changeStatus(@PathVariable Long id,@RequestParam Status status){
		return ResponseEntity.ok(userService.updateStatus(id, status));
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<UserResponseDto> deleteUser(@PathVariable Long id){
		return ResponseEntity.ok(userService.deleteUser(id));
	}
	
	@PatchMapping("/{id}/role")
	public ResponseEntity<UserResponseDto> updateUserRole(@PathVariable Long id, @Valid @RequestBody UpdateUserRoleDto dto) {
	    return ResponseEntity.ok(userService.updateUserRole(id, dto));
	}
}
