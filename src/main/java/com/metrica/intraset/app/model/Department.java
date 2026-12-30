package com.metrica.intraset.app.model;


@jakarta.persistence.Entity
public class Department {
	@jakarta.persistence.Id
	@jakarta.persistence.GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
	private int id;
	@jakarta.persistence.Column(length = 60)
	private String email;
	@jakarta.persistence.Column(nullable = false, length = 30)
	@jakarta.persistence.Enumerated(jakarta.persistence.EnumType.STRING)
	private DepartmentTye name;
}
