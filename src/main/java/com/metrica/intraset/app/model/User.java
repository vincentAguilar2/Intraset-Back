package com.metrica.intraset.app.model;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Set;
import java.util.TreeMap;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.CheckConstraint;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;

@jakarta.persistence.Entity
@jakarta.persistence.Table(name = "employee", 
				check = @CheckConstraint(
						name = "check_users_not_own_supervisor", 
						constraint = "supervisor_id <> id"))
public class User {
	@jakarta.persistence.Id
	@jakarta.persistence.GeneratedValue(strategy = jakarta.persistence.GenerationType.UUID)
	private UUID id;
	@Column(nullable = false)
	private String name;
	@jakarta.persistence.ManyToOne
	@JoinColumn(nullable = false)
	private Department department;
	@Column(nullable = false)
	@Enumerated(EnumType.STRING)
	private Set<Role> roles;
	@CreationTimestamp
	private Instant createdAt;
	@jakarta.persistence.OneToMany(mappedBy = "user")
	private TreeMap<Integer, Holiday> holidays;
	@Column(nullable = false)
	private double dailyHours;
	@jakarta.persistence.ManyToOne(fetch = FetchType.LAZY)
	private User supervisor;
	@OneToMany(mappedBy = "supervisor", fetch = FetchType.LAZY)
	private Set<User> supervised;
	@ManyToMany
	private Set<Project> projects;

	public User() {
		super();
	}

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

	public Department getDepartment() {
		return department;
	}

	public void setDepartment(Department department) {
		this.department = department;
	}

	public Set<Role> getRoles() {
		return roles;
	}

	public void setRoles(Set<Role> roles) {
		this.roles = roles;
	}

	public Instant getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Instant createdAt) {
		this.createdAt = createdAt;
	}

	public TreeMap<Integer, Holiday> getHolidays() {
		return holidays;
	}

	public void setHolidays(TreeMap<Integer, Holiday> holidays) {
		this.holidays = holidays;
	}

	public double getDailyHours() {
		return dailyHours;
	}

	public void setDailyHours(double dailyHours) {
		if (dailyHours < 24) {
			this.dailyHours = dailyHours;
		}
	}

	public User getSupervisor() {
		return supervisor;
	}

	public void setSupervisor(User supervisor) {
		this.supervisor = supervisor;
	}

	public Set<User> getSupervised() {
		return supervised;
	}

	public void setSupervised(Set<User> supervised) {
		this.supervised = supervised;
	}

	public Set<Project> getProjects() {
		return projects;
	}

	public void setProjects(Set<Project> projects) {
		this.projects = projects;
	}
}
