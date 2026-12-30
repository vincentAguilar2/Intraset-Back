package com.metrica.intraset.app.model;

import java.util.Set;
import java.util.UUID;

import org.springframework.stereotype.Component;

import jakarta.persistence.Column;
import jakarta.persistence.GenerationType;

@Component
@jakarta.persistence.Entity
@jakarta.persistence.Table(indexes = @jakarta.persistence.Index(columnList = "name", name = "CLIENT_INDEX"))
public class Client {
	@jakarta.persistence.Id
	@jakarta.persistence.GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;
	@Column(nullable = false)
	private String name;
	@Column(nullable = false)
	private String email;
	private String phoneNumber;
	@jakarta.persistence.OneToMany(mappedBy = "client")
	private Set<Project> projects;

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		if (email != null && email.toLowerCase().matches("[a-z0-9._%+-]+@[a-z0-9.-]+\\.[a-z]{2,3}")) {
			this.email = email;
		}
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		if (phoneNumber != null && phoneNumber.matches("[0-9]{9}")) {
			this.phoneNumber = phoneNumber;
		}
	}

	public Set<Project> getProjects() {
		return projects;
	}

	public void setProjects(Set<Project> projects) {
		this.projects = projects;
	}
}
