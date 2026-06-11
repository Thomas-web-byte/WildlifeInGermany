package hs.aalen;

import jakarta.persistence.Entity;
#
import jakarta.persistence.Id;

@Entity
public class Genus {
	public int getId() {
		return Id;
	}
	public void setId(int Id) {
		this.Id = Id;
	}
	public String getLatinDesignation() {
		return LatinDesignation;
	}
	public void setLatinDesignation(String latinDesignation) {
		LatinDesignation = latinDesignation;
	}
	public String getDesignation() {
		return Designation;
	}
	public void setDesignation(String designation) {
		Designation = designation;
	}
	@Id
	private int Id;
	private String LatinDesignation;
	private String Designation;



}
