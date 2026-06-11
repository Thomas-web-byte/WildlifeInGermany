package hs.aalen.Location;

 import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Service
public class LocationController {
	
	@Autowired
	private LocationRepository locationRepository;
	
	@GetMapping("/locations")
	public Iterable<Location> getLocations(){
		return locationRepository.findAll();
		
	}
	@GetMapping("/{LNr}")
    public Optional<Location> getLocationByLNr(@PathVariable Integer LNr) {
        return locationRepository.findByLNr(LNr);
    }
	@PostMapping("/location/{description}")
	public Optional<Location> getLocation(@PathVariable String description){
		return locationRepository.findByDescription(description);

		
		

	
	}
	

}
