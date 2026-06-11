package hs.aalen;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Service
public class LocationController {
	
	@Autowired
	private Location location;
	
	@GetMapping("/locations")
	public Iterable<Location> getLocations(){
		return location.findAll();
		
	}
	@GetMapping("/locations/{LNr}")
    public Optional<Location> getLocation(@PathVariable Integer LNr) {
        return location.findByLNr(LNr);
    }
	@PostMapping("/location/{description}")
	public String getLocation(@PathVariable String description){
		return description.toString();

		
		
	}
	public Location getLocation1() {
		return location;
	}

	public void setLocation(Location location) {
		this.location = location;
	}
	

}
