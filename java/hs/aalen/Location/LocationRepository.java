package hs.aalen.Location;


import java.util.Optional;

import  org.springframework.data.jpa.repository.JpaRepository;


public interface LocationRepository extends JpaRepository <Location, Integer> {
	Optional<Location> findByLNr( int LNr);
	
	Optional<Location> findByDescription(String description);
	
	

}
