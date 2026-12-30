package com.metrica.intraset.app.model;


@jakarta.persistence.Entity
public class Department {
	@jakarta.persistence.Id
	@jakarta.persistence.GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
	private int id;
	private String email;
	@jakarta.persistence.Column(nullable = false)
	@jakarta.persistence.Enumerated(jakarta.persistence.EnumType.STRING)
	private DepartmentTye name;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public DepartmentTye getName() {
		return name;
	}
	public void setName(DepartmentTye name) {
		this.name = name;
	}
	
	
}
