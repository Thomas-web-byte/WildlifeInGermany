package hs.aalen;

import java.util.List;

import hs.aalen.Location.Location;
import jakarta.persistence.Entity;



@SuppressWarnings("unused")
@Entity
public class Animal {

    @Id
    private int id;

    private String name;
    private String type;
    private String latinDesignation;

    private int estimatedWeight;
    private int estimatedHeight;
    private int estimatedAge;
    private String gender;
    @ManyToMany(mappedBy = "location")
    private String location;

    public Animal() {}
    public Animal(String name, int estimatedAge) {
        this.name = name;
        this.estimatedAge = estimatedAge;
    }


    public Animal(int id, String name, String type, int estimatedWeight, int estimatedHeight, int estimatedAge, String gender, String latinDesignation) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.estimatedWeight = estimatedWeight;
        this.estimatedHeight = estimatedHeight;
        this.estimatedAge = estimatedAge;
        this.gender = gender;
        this.latinDesignation = latinDesignation;

    }
    
    public  List<Location> getAnimalsFavourites(){
    	return getAnimalsFavourites();
    }
    public String GetLatinDesignation() {
    	return latinDesignation;
    }

    public void  setLatinDesgnation(String latinDesignation) {
    	this.latinDesignation = latinDesignation;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }
    public void setType(String type) {
        this.type = type;
    }

    public int getEstimatedWeight() {
        return estimatedWeight;
    }
    public void setEstimatedWeight(int estimatedWeight) {
        this.estimatedWeight = estimatedWeight;
    }

    public int getEstimatedHeight() {
        return estimatedHeight;
    }
    public void setEstimatedHeight(int estimatedHeight) {
        this.estimatedHeight = estimatedHeight;
    }

    public int getEstimatedAge() {
        return estimatedAge;
    }
    public void setEstimatedAge(int estimatedAge) {
        this.estimatedAge = estimatedAge;
    }

    public String getGender() {
        return gender;
    }
    public void setGender(String gender) {
        this.gender = gender;
    }

}
