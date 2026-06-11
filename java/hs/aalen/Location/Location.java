package hs.aalen.Location;
 import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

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
	private String location;
	
	@ManyToMany(mappedBy = "location")
	@JsonIgnore
	private List<Location> animalFavourites;
	
	


public void updateLocation() {


	}







public  List<Location> getAnimalsFavourites(){
	return animalFavourites;
}
public void setAniamalsFavourites(List<Location> animalFavourites) {
	this.animalFavourites = animalFavourites;
}
public String getLocation() {
	return location;
}
public void setLocation(String location) {
	this.location = location;
}
}