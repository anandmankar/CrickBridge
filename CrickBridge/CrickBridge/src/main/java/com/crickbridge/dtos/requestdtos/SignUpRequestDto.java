package com.crickbridge.dtos.requestdtos;

import java.time.LocalDate;

import com.crickbridge.entities.Role;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SignUpRequestDto {
	
	@NotBlank(message = "Please enter valid first name")
	@Size(min = 2,max = 25)
	private String userFirstName;
	
	@NotBlank(message = "Please enter valid last name")
	@Size(min = 2,max = 25)
	private String userLastName;
	
	@Email
	@NotBlank
	private String email;
	
	@NotBlank
	@Pattern(regexp = "^[6-9][0-9]{9}$",
		    message = "Enter a valid 10-digit Indian mobile number")
	private String phone;
	
	@NotBlank
	@Size(min = 8,max = 64,message = "Password should be between 8 and 64 characters")
	private String password;
	
	@NotNull
	@Past
	private LocalDate dob;
	
	private Role role;
}
