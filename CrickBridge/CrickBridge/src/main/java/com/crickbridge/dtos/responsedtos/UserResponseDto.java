package com.crickbridge.dtos.responsedtos;

import java.time.LocalDate;

import com.crickbridge.entities.Role;
import com.crickbridge.entities.Status;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserResponseDto {
	    private Long id;
	    private String userFirstName;
	    private String userLastName;
	    private String email;
	    private String phone;
	    private LocalDate dob;
	    private Role role;
	    private Status status;
}
