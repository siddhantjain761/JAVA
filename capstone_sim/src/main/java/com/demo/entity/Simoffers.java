package com.demo.entity;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;

@Entity
public class Simoffers {
	@Id
	@Column(name="offerId")
	private int offerId;
	@Column(name="callQty")
	private int callQty;
	@Column(name="cost")
	private int cost;
	@Column(name="dataQty")
	private int dataQty;
	private int duration;
	@Column(name="offerName")
	private int offerName;
	@OneToOne(cascade=CascadeType.ALL)
	@JoinColumn(name="simId",unique = true)
	private Simdetails simdetails;
	public Simdetails getSimdetails() {
		return simdetails;
	}
	public void setSimdetails(Simdetails simdetails) {
		this.simdetails = simdetails;
	}
	public int getOfferId() {
		return offerId;
	}
	public void setOfferId(int offerId) {
		this.offerId = offerId;
	}
	public int getCallQty() {
		return callQty;
	}
	public void setCallQty(int callQty) {
		this.callQty = callQty;
	}
	public int getCost() {
		return cost;
	}
	public void setCost(int cost) {
		this.cost = cost;
	}
	public int getDataQty() {
		return dataQty;
	}
	public void setDataQty(int dataQty) {
		this.dataQty = dataQty;
	}
	public int getDuration() {
		return duration;
	}
	public void setDuration(int duration) {
		this.duration = duration;
	}
	public int getOfferName() {
		return offerName;
	}
	public void setOfferName(int offerName) {
		this.offerName = offerName;
	}
	 
	

}
