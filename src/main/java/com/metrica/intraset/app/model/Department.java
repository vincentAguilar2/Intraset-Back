package com.metrica.intraset.app.model;

import java.util.UUID;

@jakarta.persistence.Entity
public class Department {
	@jakarta.persistence.Id
	@jakarta.persistence.GeneratedValue(strategy = jakarta.persistence.GenerationType.UUID)
	private UUID id;
	private String email;
	@jakarta.persistence.Column(nullable = false)
	@jakarta.persistence.Enumerated(jakarta.persistence.EnumType.STRING)
	private DepartmentType name;

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public DepartmentType getName() {
		return name;
	}

	public void setName(DepartmentType name) {
		this.name = name;
	}
}
