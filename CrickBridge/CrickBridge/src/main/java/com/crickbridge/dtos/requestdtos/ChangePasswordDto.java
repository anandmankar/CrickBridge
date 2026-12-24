package com.crickbridge.dtos.requestdtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class ChangePasswordDto {
	@NotBlank
	private String oldPassword;
	
	@NotBlank
	@Size(max = 64 , min = 8,message = "password should be minimum 8 character")
	private String newPassword;
}
