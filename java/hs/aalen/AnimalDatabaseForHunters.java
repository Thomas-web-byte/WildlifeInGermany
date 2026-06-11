package hs.aalen;

import java.util.List;

public interface AnimalDatabaseForHunters extends CrudRepository<Animal, Integer> {

    List<Animal> findByLatinDesignation(String latinDesignation);

    Animal findByName(String name);

    List<Animal> findByType(String type);

	void save(Animal animal);


}



