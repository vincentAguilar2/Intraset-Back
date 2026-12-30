package com.metrica.intraset.app.model;


@jakarta.persistence.Entity
public class Holiday {
	@jakarta.persistence.Id
	@jakarta.persistence.GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
	private int id;
	@jakarta.persistence.Column(nullable = false)
	private int availableDays;
	@jakarta.persistence.Column(nullable = false)
	private int currentYear;
	@jakarta.persistence.OneToOne(mappedBy = "holidays")
	private User user;
	public int getId() {
		return id;
	}
	public void setId(int id) {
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
		this.currentYear = currentYear;
	}
	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}

	

}	
