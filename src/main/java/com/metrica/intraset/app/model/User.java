package com.metrica.intraset.app.model;

import java.sql.Timestamp;
import java.util.Date;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;





@jakarta.persistence.Entity
@Table(name = "employee")
public class User {
	@jakarta.persistence.Id
	@jakarta.persistence.GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
	private int id;
	@Column(nullable = false)
	private String name;
	@jakarta.persistence.ManyToOne()
	@JoinColumn(nullable = false)
	private Department department;
	@Column(nullable = false)
	@Enumerated(EnumType.STRING)
	private List<Role> roles;
	//TODO aspecto
	private Date createdAt;
	@jakarta.persistence.OneToOne
	private Holiday holidays;
	@Column(nullable = false)
	private double dailyHours;
	
	
	
}
