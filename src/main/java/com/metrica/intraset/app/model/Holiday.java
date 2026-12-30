package com.metrica.intraset.app.model;

import java.util.UUID;

@jakarta.persistence.Entity
public class Holiday {
	@jakarta.persistence.Id
	@jakarta.persistence.GeneratedValue(strategy = jakarta.persistence.GenerationType.UUID)
	private UUID id;
	@jakarta.persistence.Column(nullable = false)
	private int availableDays;
	@jakarta.persistence.Column(nullable = false)
	private int currentYear;
	@jakarta.persistence.ManyToOne
	private User user;

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public int getAvailableDays() {
		return availableDays;
	}

	public void setAvailableDays(int availableDays) {
		this.availableDays = availableDays;
	}

	public int getCurrentYear() {
		return currentYear;
	}

	public void setCurrentYear(int currentYear) {
		if (String.valueOf(currentYear).matches("[0-9]{4}")) {
			this.currentYear = currentYear;
		}
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}
}
