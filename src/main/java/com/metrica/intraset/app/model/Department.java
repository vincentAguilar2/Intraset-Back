package com.metrica.intraset.app.model;


@jakarta.persistence.Entity
public class Department {
	@jakarta.persistence.Id
	@jakarta.persistence.GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
	private int id;
}
