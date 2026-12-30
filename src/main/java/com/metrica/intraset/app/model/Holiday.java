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
}	
