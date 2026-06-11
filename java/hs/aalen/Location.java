package hs.aalen;
package hs.aalen.Location;

import java.util.Optional;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Location {
	public int getLNr() {
		return LNr;
	}
	public void setLNr(int lNr) {
		LNr = lNr;
	}
	public String getDescription() {
		return Description;
	}
	public void setDescription(String description) {
		Description = description;
	}
	public String getShorttitle() {
		return Shorttitle;
	}
	public void setShorttitle(String shorttitle) {
		Shorttitle = shorttitle;
	}
	public double getLongitude() {
		return Longitude;
	}
	public void setLongitude(double longitude) {
		Longitude = longitude;
	}
	public double getLattitude() {
		return Lattitude;
	}
	public void setLattitude(double lattitude) {
		Lattitude = lattitude;
	}
	@Id
	private int LNr;
	private String Description;
	private String Shorttitle;
	private double Longitude;
	private double Lattitude;


public void updateLocation() {


	}
public Iterable<Location> findAll() {
	// TODO Auto-generated method stub
	return null;
}
public Optional<Location> findByLNr(Integer lNr2) {
	// TODO Auto-generated method stub
	return null;
}
}