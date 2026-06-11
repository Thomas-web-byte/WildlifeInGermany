package hs.aalen;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Snakes {
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getEstimatedWeight() {
		return EstimatedWeight;
	}
	public void setEstimatedWeight(int estimatedWeight) {
		EstimatedWeight = estimatedWeight;
	}
	public int getEstimatedLength() {
		return EstimatedLength;
	}
	public void setEstimatedLength(int estimatedLength) {
		EstimatedLength = estimatedLength;
	}
	public String getToxicity() {
		return Toxicity;
	}
	public void setToxicity(String toxicity) {
		Toxicity = toxicity;
	}
	@Id
	private int id;
	private int EstimatedWeight;
	private int EstimatedLength;
	private String Toxicity;

}
