package com.metrica.intraset.credentials.model;

import jakarta.persistence.Column;

@jakarta.persistence.Entity
public class UserCredentials {
	@jakarta.persistence.Id
	@jakarta.persistence.GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
	private int id;
	@Column(unique = true, updatable = false)
	private String email;
	//TODO encriptado
	@Column(nullable = false, updatable = false)
	private String password;
}
