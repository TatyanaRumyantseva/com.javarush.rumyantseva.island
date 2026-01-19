package entity.island;

import config.Configuration;
import config.Settings;
import entity.Animal;
import entity.Plant;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;


public class Island{
    public Location[][] locations;
    private final int width;
    private final int height;
    private final ScheduledExecutorService scheduler;
    private int currentTick = 0;
    private volatile boolean simulationRunning = true;

    public Island(int width, int height){
        this.width = width;
        this.height = height;
        this.locations = new Location[height][width];
        this.scheduler = Executors.newScheduledThreadPool(Configuration.Multithreading.CORE_POOL_SIZE);
        initializeLocations();
    }
    private void initializeLocations() {
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                locations[y][x] = new Location(x, y);
            }
        }
    }
    public Location getLocation(int x, int y) {
        if (x >= 0 && x < width && y >= 0 && y < height) {
            return locations[y][x];
        }
        return null;
    }
    public void startSimulation() {
        scheduler.scheduleAtFixedRate(this::processAnimals, 0, Settings.SIMULATION_TICK_DURATION_MS, TimeUnit.MILLISECONDS);
        scheduler.scheduleAtFixedRate(this::growPlants,
                Settings.SIMULATION_TICK_DURATION_MS,
                Settings.SIMULATION_TICK_DURATION_MS * Settings.PLANT_GROWTH_INTERVAL_TICKS,
                TimeUnit.MILLISECONDS);

        scheduler.scheduleAtFixedRate(this::moveAnimals,
                0, Settings.SIMULATION_TICK_DURATION_MS, TimeUnit.MILLISECONDS);

        scheduler.scheduleAtFixedRate(this::printStatistics,
                Settings.SIMULATION_TICK_DURATION_MS,
                Settings.SIMULATION_TICK_DURATION_MS * Settings.STATISTICS_INTERVAL_TICKS,
                TimeUnit.MILLISECONDS);

        scheduler.scheduleAtFixedRate(this::checkStopCondition,
                Settings.SIMULATION_TICK_DURATION_MS * 5,
                Settings.SIMULATION_TICK_DURATION_MS * 5,
                TimeUnit.MILLISECONDS);
    }
    private void processAnimals() {
        if (!simulationRunning) return;
        currentTick++;
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                locations[y][x].update();
            }
        }
    }
    private void moveAnimals() {
        if (!simulationRunning) return;
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                Location location = locations[y][x];
                if (location != null) {
                    List<Animal> animalsToMove = new ArrayList<>(location.getAnimals());
                    for (Animal animal : animalsToMove) {
                        if (animal.isAlive() && animal.isHungry()) {
                            boolean moved = false;
                            for (int attempt = 0; attempt < 3 && !moved; attempt++) {
                            int[] direction = animal.chooseDirection();
                            int newCoordX = x + direction[0];
                            int newCoordY = y + direction[1];
                            if (newCoordX >= 0 && newCoordX < width && newCoordY >= 0 && newCoordY < height) {
                                Location newLocation = locations[newCoordY][newCoordX];
                                if (newLocation != null && newLocation.addAnimal(animal)) {
                                    location.removeAnimal(animal);
                                    moved = true;
                                }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    private void growPlants() {
        if (!simulationRunning) return;
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                locations[y][x].growRandomPlants();
            }
        }
    }
    private void printStatistics() {
        if (!simulationRunning) return;

        int totalPlants = 0;
        Map<String, Integer> animalStats = new HashMap<>();

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                Location location = locations[y][x];
                if (location != null) {
                    totalPlants += location.getPlantCount();

                    for (Animal animal : location.getAnimals()) {
                        if (animal.isAlive()) {
                            String animalStr = animal.toString(); // 🐺
                            String animalName = animal.getClass().getSimpleName();
                            String key = animalStr + " " + animalName;
                            animalStats.put(key, animalStats.getOrDefault(key, 0) + 1);
                        }
                    }
                }
            }
        }

        System.out.printf("=== День %d ===%n", currentTick);
        System.out.println(new Plant() + ": " + totalPlants);
        if (!animalStats.isEmpty()) {
            animalStats.entrySet().stream()
                    .sorted(Map.Entry.comparingByKey())
                    .forEach(entry ->
                            System.out.printf("  %s: %d%n", entry.getKey(), entry.getValue()));
             }
        System.out.println("=================");
    }

    private void checkStopCondition() {
        int totalAnimals = 0;

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                Location location = locations[y][x];
                if (location != null) {
                    totalAnimals += location.getAnimalCount();
                }
            }
        }
        if (totalAnimals == 0) {
            System.out.println("Все животные умерли. Симуляция завершена.");
            stopSimulation();
        }
    }
    public void stopSimulation() {
        simulationRunning = false;
        scheduler.shutdown();
        try {
            if (!scheduler.awaitTermination(5, TimeUnit.SECONDS)) {
                scheduler.shutdownNow();
            }
        } catch (InterruptedException e) {
            scheduler.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
    public int getTotalAnimals() {
        int total = 0;
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                Location location = locations[y][x];
                if (location != null) {
                    total += location.getAnimalCount();
                }
            }
        }
        return total;
    }
}
