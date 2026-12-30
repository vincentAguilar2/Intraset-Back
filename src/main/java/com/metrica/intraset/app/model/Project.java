package com.metrica.intraset.app.model;

import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;

@jakarta.persistence.Entity
public class Project {
	@jakarta.persistence.Id
	@jakarta.persistence.GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
	private int id;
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
	public int getId() {
		return id;
	}
	public void setId(int id) {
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
		this.email = email;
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
