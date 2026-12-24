package com.crickbridge.entities;

import java.time.LocalDate;

import jakarta.annotation.Nonnull;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Table(name="user")
@Entity
public class User extends BaseAuditEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Nonnull
	@Column(name="user_first_name")
	private String userFirstName;
	
	@Nonnull
	@Column(name="user_last_name")
	private String userLastName;
	
	@Nonnull
	@Column(unique=true,nullable=false)
	private String email;
	
	@Nonnull
	@Column(unique=true,nullable=false)
	private String phone;
	
	@Nonnull
	@Column(nullable=false)
	private String password;
	
	@Nonnull
	@Column(name="dob")
	private LocalDate dob;
	
	@Nonnull
	@Enumerated(EnumType.STRING)
	private Role role;
	
	@Nonnull
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private Status status;
	
}
