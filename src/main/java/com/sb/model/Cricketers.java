package com.sb.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.NoArgsConstructor;

@Entity
public class Cricketers {
	@Id
	//@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int jno;
	
	@Column
	private String cname;
	
	@Column 
	private String country;
	
	public Cricketers(int jno, String cname, String country) {
		this.jno = jno;
		this.cname = cname;
		this.country = country;
	}
	public Cricketers() {

	}

	public int getJno() {
		return jno;
	}

	public void setJno(int jno) {
		this.jno = jno;
	}

	public String getCname() {
		return cname;
	}

	public void setCname(String cname) {
		this.cname = cname;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}
	
	

}
