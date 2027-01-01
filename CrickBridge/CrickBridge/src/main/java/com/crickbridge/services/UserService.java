package com.crickbridge.services;

import java.util.List;

import com.crickbridge.dtos.requestdtos.ChangePasswordDto;
import com.crickbridge.dtos.requestdtos.LoginRequestDto;
import com.crickbridge.dtos.requestdtos.SignUpRequestDto;
import com.crickbridge.dtos.requestdtos.UpdateUserDto;
import com.crickbridge.dtos.requestdtos.UpdateUserRoleDto;
import com.crickbridge.dtos.responsedtos.UserResponseDto;
import com.crickbridge.entities.Status;

public interface UserService {
	UserResponseDto signUp(SignUpRequestDto dto);
	
    String signIn(LoginRequestDto dto);
    
    UserResponseDto getUserById(Long id);
    
    String changePassword(Long id,ChangePasswordDto dto);
    
    List<UserResponseDto> getAllUsers();
    
    UserResponseDto updateUser(Long id,UpdateUserDto dto);
    
    UserResponseDto updateStatus(Long id,Status status);
    
    UserResponseDto deleteUser(Long id);
    
    UserResponseDto updateUserRole(Long id, UpdateUserRoleDto dto);
}
