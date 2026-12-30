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
}
