package hs.aalen;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AnimalController {

	

    @Autowired
    private AnimalDatabaseForHunters animalDatabaseForHunters;

    @GetMapping("/animals")
    public Iterable<Animal> getAnimals() {
        return animalDatabaseForHunters.findAll();
    }

    @GetMapping("/animals/{id}")
    public Optional<Animal> getAnimal(@PathVariable Integer id) {
        return animalDatabaseForHunters.findById(id);
    }

    @PostMapping("/animals")
    public void addAnimal(@RequestBody Animal animal) {
        animalDatabaseForHunters.save(animal);
    }

    @PutMapping("/animals/{name}")
    public void updateAnimal(@PathVariable String name, @RequestBody Animal updated) {
        Animal existing = animalDatabaseForHunters.findByName(name);
        if (existing != null) {
            existing.setType(updated.getType());
            existing.setEstimatedWeight(updated.getEstimatedWeight());
            existing.setEstimatedHeight(updated.getEstimatedHeight());
            existing.setEstimatedAge(updated.getEstimatedAge());
            existing.setGender(updated.getGender());
            animalDatabaseForHunters.save(existing);
        }
    }

    @GetMapping("/animalsbytype/{type}")
    public List<Animal> getAnimalsByType(@PathVariable String type) {
        return animalDatabaseForHunters.findByType(type);
    }
    @GetMapping("/animals")
    public List<Animal> getAll() {
        return animalDatabaseForHunters.findAll();
    }
    @GetMapping("/animals")
    public List<Animal> getAllAnimals() {
        return animalDatabaseForHunters.findAll();
    }
    @GetMapping("/animals")
    public String test() {
        return "Animals endpoint works!";
    }
    @GetMapping("/animals")
    public String animals() {
        return "Hello Animals!";
    }

}

