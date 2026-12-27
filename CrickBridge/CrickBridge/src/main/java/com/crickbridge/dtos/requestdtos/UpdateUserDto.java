package com.crickbridge.dtos.requestdtos;

import java.time.LocalDate;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor

public class UpdateUserDto {
	@Size(min = 2, max = 25)
    private String userFirstName;

    @Size(min = 2, max = 25)
    private String userLastName;

    @Email
    private String email;

    @Pattern(regexp = "^[6-9][0-9]{9}$")
    private String phone;

    @Past
    private LocalDate dob;
}
