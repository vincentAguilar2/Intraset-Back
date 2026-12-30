package com.metrica.intraset.app.model;

import java.util.Date;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@jakarta.persistence.Entity
public class HolidayRequest {
	@jakarta.persistence.Id
	@jakarta.persistence.GeneratedValue(strategy = jakarta.persistence.GenerationType.UUID)
	private UUID id;
	@Column(nullable = false)
	private Date holidayStart;
	@Column(nullable = false)
	private Date holidayEnd;
	@Column(nullable = false)
	@jakarta.persistence.Enumerated(jakarta.persistence.EnumType.STRING)
	private RequestState state;
	@OneToOne
	@JoinColumn(nullable = false)
	private Client petitioner;
	@OneToOne
	@JoinColumn(nullable = false)
	private Client supervisor;

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public Date getHolidayStart() {
		return holidayStart;
	}

	public void setHolidayStart(Date holidayStart) {
		this.holidayStart = holidayStart;
	}

	public Date getHolidayEnd() {
		return holidayEnd;
	}

	public void setHolidayEnd(Date holidayEnd) {
		this.holidayEnd = holidayEnd;
	}

	public RequestState getState() {
		return state;
	}

	public void setState(RequestState state) {
		this.state = state;
	}

	public Client getPetitioner() {
		return petitioner;
	}

	public void setPetitioner(Client petitioner) {
		this.petitioner = petitioner;
	}

	public Client getSupervisor() {
		return supervisor;
	}

	public void setSupervisor(Client supervisor) {
		this.supervisor = supervisor;
	}
}
