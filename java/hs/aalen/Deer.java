package hs.aalen;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Deer extends Animal {
	public Deer() {}
	public Deer(int id, String LatinDesignation, String Designation) {}
	@Override
	public int getId() {
		return id;
	}
	@Override
	public void setId(int id) {
		this.id = id;


	}
	@Id
	private int id;

}
