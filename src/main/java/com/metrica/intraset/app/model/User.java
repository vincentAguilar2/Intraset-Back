package com.metrica.intraset.app.model;

import java.util.Date;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;



@jakarta.persistence.Entity
@Table(name = "employee")
public class User {
	@jakarta.persistence.Id
	@jakarta.persistence.GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
	private int id;
	@Column(nullable = false, length = 120)
	private String name;
	@jakarta.persistence.ManyToOne()
	@JoinColumn(nullable = false)
	private Department department;
	@Column(nullable = false)
	@Enumerated(EnumType.STRING)
	private Set<Role> roles;
	//TODO aspecto
	private Date createdAt;
	@jakarta.persistence.OneToOne
	private Holiday holidays;
	@Column(nullable = false)
	private double dailyHours;
	@jakarta.persistence.ManyToOne(fetch = FetchType.LAZY)
	@jakarta.persistence.JoinColumn(name = "supervised")
	//TODO añadir restricciones en BBDD
	private User supervisor;
	@ManyToMany(mappedBy = "supervisor", fetch = FetchType.LAZY)
	private Set<User> supervised;
	@ManyToMany
	private Set<Project> projects;
	
	
	
	
}
