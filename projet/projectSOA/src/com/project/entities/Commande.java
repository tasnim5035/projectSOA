package com.project.entities;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.Transient;

@Entity
public class Commande {
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	private long id;
	@Lob
	private String description ;
	@Transient
	private float monatnt;
	@ManyToOne
	@JoinColumn(name="client_id" , referencedColumnName="id")
	private Client client;
	
	private float totalAvecTVA;

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public float getMonatnt() {
		return monatnt;
	}

	public void setMonatnt(float monatnt) {
		this.monatnt = monatnt;
	}

	public Client getClient() {
		return client;
	}

	public void setClient(Client client) {
		this.client = client;
	}

	public float getTotalAvecTVA() {
		return (float) (this.monatnt*1.2);
	}

	public void setTotalAvecTVA(float totalAvecTVA) {
		this.totalAvecTVA = totalAvecTVA;
	}
	
	
}
