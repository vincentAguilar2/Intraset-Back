package com.metrica.intraset.app.model;

import java.util.Set;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;

@jakarta.persistence.Entity
public class Project {
	@jakarta.persistence.Id
	@jakarta.persistence.GeneratedValue(strategy = jakarta.persistence.GenerationType.UUID)
	private UUID id;
	@Column(nullable = false)
	private String name;
	@Column(nullable = false)
	private String managerName;
	@Column(nullable = false)
	private String email;
	@jakarta.persistence.ManyToOne
	@JoinColumn(nullable = false)
	private Client client;
	@jakarta.persistence.ManyToMany
	private Set<User> user;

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

	public String getManagerName() {
		return managerName;
	}

	public void setManagerName(String managerName) {
		this.managerName = managerName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		if (email != null && email.toLowerCase().matches("[a-z0-9._%+-]+@[a-z0-9.-]+\\.[a-z]{2,3}") && email != null) {
			this.email = email;
		}
	}

	public Client getClient() {
		return client;
	}

	public void setClient(Client client) {
		this.client = client;
	}

	public Set<User> getUser() {
		return user;
	}

	public void setUser(Set<User> user) {
		this.user = user;
	}
}
