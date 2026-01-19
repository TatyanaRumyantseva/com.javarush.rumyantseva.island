package entity.island;
import entity.Animal;
import config.Settings;
import entity.Plant;
import util.Random;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Location {
    private final int coordX;
    private final int coordY;
    private final List<Plant> plants = new CopyOnWriteArrayList<>();
    private final List<Animal> animals = new CopyOnWriteArrayList<>();

    public Location(int coordX, int coordY) {
        this.coordX = coordX;
        this.coordY = coordY;
    }
    public int getAnimalCount() {
        return animals.size();
    }
    public int getPlantCount() {
        return plants.size();
    }
    public boolean addAnimal(Animal animal) {
        if (animal == null || !animal.isAlive()) {
            return false;
        }
        Class<?> animalClass = animal.getClass();
        long count = animals.stream()
                .filter(a -> a.getClass().equals(animalClass))
                .count();
        int max = Settings.getMaxPerLocation(animalClass);
        if (count >= max) {
            return false;
        }
        animals.add(animal);
        return true;
    }
    public void removeAnimal(Animal animal) {
        animals.remove(animal);
    }
    public List<Animal> getAnimals() {
        return new ArrayList<>(animals);
    }
    public boolean addPlant(Plant plant) {
        if (plant == null || !plant.isAlive()) {
            return false;
        } if (plants.size() >= Settings.MAX_PLANTS_PER_LOCATION) {
            return false;
        }
        plants.add(plant);
        return true;
    }
    public int growRandomPlants() {
        int added = 0;
        int toAdd = Random.getRandomInt(0, 10);
        for (int i = 0; i < toAdd; i++) {
            if (addPlant(new Plant())) {
                added++;
            } else {
                break;
            }
        }
        return added;
    }
    public void update() {
        animals.removeIf(animal -> !animal.isAlive());
        plants.removeIf(plant -> !plant.isAlive());
        processEating();
        for (Animal animal : animals) {
            animal.update();
        }
        processReproduction();
    }
    private void processEating() {
        List<Animal> animalsCopy = new ArrayList<>(animals);
        List<Plant> plantsCopy = new ArrayList<>(plants);
        for (Animal animal : animalsCopy) {
            if (!animal.isAlive() || !animal.isHungry()) continue;
            if (animal instanceof entity.predator.Predator) {
                for (Animal prey : animalsCopy) {
                    if (prey != animal && prey.isAlive()) {
                        if (animal.eat(prey)) {
                            break;
                        }
                    }
                }
            }
            else if (animal instanceof entity.herbivore.Herbivore) {
                for (Plant plant : plantsCopy) {
                    if (plant.isAlive()) {
                        if (animal.eat(plant)) {
                            break;
                        }
                    }
                }
            }
        }
    }
    public void processReproduction() {
        List<Animal> animalsCopy = new ArrayList<>(animals);
        for (int i = 0; i < animalsCopy.size(); i++) {
            Animal animal1 = animalsCopy.get(i);
            if (!animal1.isAlive() || !animal1.canReproduce()) continue;
            for (int j = i + 1; j < animalsCopy.size(); j++) {
                Animal animal2 = animalsCopy.get(j);
                if (!animal2.isAlive() || !animal2.canReproduce()) continue;
                if (animal1.getClass().equals(animal2.getClass())) {
                    Animal offspring = animal1.reproduce(animal2);
                    if (offspring != null) {
                        addAnimal(offspring);
                    }
                }
            }
        }
    }
        @Override
        public String toString () {
            return String.format("Location[%d,%d]: %d animals, %d plants",
                    coordX, coordY, animals.size(), plants.size());
        }
    }

