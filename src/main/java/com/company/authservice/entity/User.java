package com.company.authservice.entity;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Entity
@Table(name = "users")
@Data
@RequiredArgsConstructor
public class User {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int userId;
	@Column
	private String userFname;
	@Column
	private String userLname;

	@Column
	private String department;
	@Column
	private LocalDate birthDate;
	@Column
	private String address;
	@Column
	private String email;
	@Column
	private String phoneNumber;
	@Column
	private String password;
	@Column
	private String createdBy;

	@Column
	private LocalDate createdDate;

	@Column
	private String modifiedBy;

	@Column
	private LocalDate modifiedDate;

	@ManyToMany(mappedBy = "users")
	private List<Team> teams;
}