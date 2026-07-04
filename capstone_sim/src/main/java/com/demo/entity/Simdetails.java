package com.demo.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToOne;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@JsonIgnoreProperties(value = {"Simoffers"})
public class Simdetails {
	 @Id
	 @Column(name="simId")
	 private int simId;
	 @Column(name="serviveNumber")
	private int serviceNumber;
	 @Column(name="simNumber")
    private int simNumber;
	 @Column(name="simStatus")
    private String simStatus;
	@OneToOne(mappedBy = "simdetails") 
	private Simoffers Simoffers;
	public int getSimId() {
		return simId;
	}
	public void setSimId(int simId) {
		this.simId = simId;
	}
	 
	 
	public Simoffers getSimoffers() {
		return Simoffers;
	}
	public void setSimoffers(Simoffers simoffers) {
		Simoffers = simoffers;
	}
	public int getServiceNumber() {
		return serviceNumber;
	}
	public void setServiceNumber(int serviceNumber) {
		this.serviceNumber = serviceNumber;
	}
	public int getSimNumber() {
		return simNumber;
	}
	public void setSimNumber(int simNumber) {
		this.simNumber = simNumber;
	}
	public String getSimStatus() {
		return simStatus;
	}
	public void setSimStatus(String simStatus) {
		this.simStatus = simStatus;
	}
}
