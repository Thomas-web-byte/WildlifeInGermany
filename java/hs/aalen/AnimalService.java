package hs.aalen;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AnimalService {

    @Autowired
    private AnimalDatabaseForHunters repo;

    public List<Animal> getAnimals() {
        List<Animal> animals = new ArrayList<>();
        repo.findAll().forEach(animals::add);
        return animals;
    }

    public void addAnimal(Animal animal) {
        repo.save(animal);
    }
}
