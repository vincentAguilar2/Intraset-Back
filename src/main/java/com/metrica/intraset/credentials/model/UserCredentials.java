package com.metrica.intraset.credentials.model;

import java.util.UUID;

import jakarta.persistence.Column;

@jakarta.persistence.Entity
public class UserCredentials {
	@jakarta.persistence.Id
	@jakarta.persistence.GeneratedValue(strategy = jakarta.persistence.GenerationType.UUID)
	private UUID id;
	@Column(unique = true, updatable = false)
	private String email;
	// TODO encriptado
	@Column(nullable = false, updatable = false)
	private String password;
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
		if (email.toLowerCase().matches("[a-z0-9._%+-]+@[a-z0-9.-]+\\.[a-z]{2,3}") && email != null) {
			this.email = email;
		}
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	
	
}
