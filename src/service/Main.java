package service;

import config.Configuration;
import config.Settings;
import entity.Animal;
import entity.Plant;
import entity.island.Island;
import entity.island.Location;
import repository.Fabric;
import util.Random;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Island Simulation ===");
        System.out.printf("Island size: %dx%d%n", Settings.ISLAND_WIDTH, Settings.ISLAND_HEIGHT);

        Island island = new Island(Settings.ISLAND_WIDTH, Settings.ISLAND_HEIGHT);
        initializeIsland(island);
        island.startSimulation();

        try {
            while (true) {
                Thread.sleep(2000);
                int totalAnimals = island.getTotalAnimals();
                if (totalAnimals == 0) {
                    System.out.println("Все животные умерли. Завершение симуляции.");
                    break;
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        island.stopSimulation();
        System.out.println("Simulation completed!");
    }

    private static void initializeIsland(Island island) {
        for (int y = 0; y < Settings.ISLAND_HEIGHT; y++) {
            for (int x = 0; x < Settings.ISLAND_WIDTH; x++) {
                Location location = island.getLocation(x, y);
                for (int i = 0; i < 20; i++) {
                    location.addPlant(new Plant());
                }
            }
        }

    addAnimals(island, entity.predator.Wolf .class, Random.getRandomInt(Configuration.AnimalRandomCount.MIN_RANDOM_ANIMAL_COUNT,
            Configuration.AnimalRandomCount.MAX_RANDOM_ANIMAL_COUNT));

    addAnimals(island, entity.predator.Boa .class, Random.getRandomInt(Configuration.AnimalRandomCount.MIN_RANDOM_ANIMAL_COUNT,
            Configuration.AnimalRandomCount.MAX_RANDOM_ANIMAL_COUNT));

    addAnimals(island, entity.predator.Fox .class, Random.getRandomInt(Configuration.AnimalRandomCount.MIN_RANDOM_ANIMAL_COUNT,
            Configuration.AnimalRandomCount.MAX_RANDOM_ANIMAL_COUNT));

    addAnimals(island, entity.predator.Bear .class, Random.getRandomInt(Configuration.AnimalRandomCount.MIN_RANDOM_ANIMAL_COUNT,
            Configuration.AnimalRandomCount.MAX_RANDOM_ANIMAL_COUNT));

    addAnimals(island, entity.predator.Eagle .class, Random.getRandomInt(Configuration.AnimalRandomCount.MIN_RANDOM_ANIMAL_COUNT,
            Configuration.AnimalRandomCount.MAX_RANDOM_ANIMAL_COUNT));

    addAnimals(island, entity.herbivore.Horse .class, Random.getRandomInt(Configuration.AnimalRandomCount.MIN_RANDOM_ANIMAL_COUNT,
            Configuration.AnimalRandomCount.MAX_RANDOM_ANIMAL_COUNT));

    addAnimals(island, entity.herbivore.Deer .class, Random.getRandomInt(Configuration.AnimalRandomCount.MIN_RANDOM_ANIMAL_COUNT,
            Configuration.AnimalRandomCount.MAX_RANDOM_ANIMAL_COUNT));

    addAnimals(island, entity.herbivore.Rabbit .class, Random.getRandomInt(Configuration.AnimalRandomCount.MIN_RANDOM_ANIMAL_COUNT,
            Configuration.AnimalRandomCount.MAX_RANDOM_ANIMAL_COUNT));

    addAnimals(island, entity.herbivore.Mouse .class, Random.getRandomInt(Configuration.AnimalRandomCount.MIN_RANDOM_ANIMAL_COUNT,
            Configuration.AnimalRandomCount.MAX_RANDOM_ANIMAL_COUNT));

    addAnimals(island, entity.herbivore.Goat .class, Random.getRandomInt(Configuration.AnimalRandomCount.MIN_RANDOM_ANIMAL_COUNT,
            Configuration.AnimalRandomCount.MAX_RANDOM_ANIMAL_COUNT));

    addAnimals(island, entity.herbivore.Sheep .class, Random.getRandomInt(Configuration.AnimalRandomCount.MIN_RANDOM_ANIMAL_COUNT,
            Configuration.AnimalRandomCount.MAX_RANDOM_ANIMAL_COUNT));

    addAnimals(island, entity.herbivore.Boar .class, Random.getRandomInt(Configuration.AnimalRandomCount.MIN_RANDOM_ANIMAL_COUNT,
            Configuration.AnimalRandomCount.MAX_RANDOM_ANIMAL_COUNT));

    addAnimals(island, entity.herbivore.Buffalo .class, Random.getRandomInt(Configuration.AnimalRandomCount.MIN_RANDOM_ANIMAL_COUNT,
            Configuration.AnimalRandomCount.MAX_RANDOM_ANIMAL_COUNT));

    addAnimals(island, entity.herbivore.Duck .class, Random.getRandomInt(Configuration.AnimalRandomCount.MIN_RANDOM_ANIMAL_COUNT,
            Configuration.AnimalRandomCount.MAX_RANDOM_ANIMAL_COUNT));

    addAnimals(island, entity.herbivore.Caterpillar .class, Random.getRandomInt(Configuration.AnimalRandomCount.MIN_RANDOM_ANIMAL_COUNT,
            Configuration.AnimalRandomCount.MAX_RANDOM_ANIMAL_COUNT));

}
    private static void addAnimals(Island island, Class<? extends Animal> animalClass, int count) {
        for (int i = 0; i < count; i++) {
            int x = Random.getRandomInt(0, Settings.ISLAND_WIDTH - 1);
            int y = Random.getRandomInt(0, Settings.ISLAND_HEIGHT - 1);

            Animal animal = Fabric.createAnimal(animalClass);
            island.getLocation(x, y).addAnimal(animal);
        }
    }
}
