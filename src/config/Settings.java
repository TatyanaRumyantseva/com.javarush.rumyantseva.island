package config;

import entity.Animal;
import entity.herbivore.*;
import entity.predator.*;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class Settings {

    public static final int ISLAND_WIDTH = 100;
    public static final int ISLAND_HEIGHT = 20;

    public static final int SIMULATION_TICK_DURATION_MS = 1000; // 1 секунда между тактами
    public static final int PLANT_GROWTH_INTERVAL_TICKS = 5; // Растения растут каждые 3 такта
    public static final int STATISTICS_INTERVAL_TICKS = 1; // Статистика выводится каждые 5 тактов
    public static final int MAX_PLANTS_PER_LOCATION = 100;
    public static final Map<Class<?>, Integer> ANIMAL_MAX_PER_LOCATION = new ConcurrentHashMap<Class<?>, Integer>();
    public static final Map<Class<?>, Integer> ANIMAL_MAX_SPEED = new ConcurrentHashMap<Class<?>, Integer>();
    public static final Map<Class<?>, Double> ANIMAL_FOOD_REQUIRED = new ConcurrentHashMap<Class<?>, Double>();
    public static final Map<Class<?>, Double> ANIMAL_WEIGHT = new ConcurrentHashMap<Class<?>, Double>();

    public static final Map<Class<?>, Map<Class<?>, Integer>> EAT_PROBABILITIES = new ConcurrentHashMap<Class<?>, Map<Class<?>, Integer>>();

    static {
        initializeAnimalSettings();
        initializeEatProbabilities();
    }

    private static void initializeAnimalSettings() {
        initAnimal(Wolf.class, 30, 3, 50, 8);
        initAnimal(Boa.class, 30, 1, 15, 3);
        initAnimal(Fox.class, 30, 2, 8, 2);
        initAnimal(Bear.class, 5, 2, 500, 80);
        initAnimal(Eagle.class, 20, 3, 6, 1);

        initAnimal(Horse.class, 20, 4, 400, 60);
        initAnimal(Deer.class, 20, 4, 300,50);
        initAnimal(Rabbit.class, 150, 2, 2,0.45);
        initAnimal(Mouse.class, 500, 1, 0.05, 0.01);
        initAnimal(Goat.class, 140, 3, 60,10);
        initAnimal(Sheep.class, 140, 3, 70, 15);
        initAnimal(Boar.class, 50, 2,400, 50);
        initAnimal(Buffalo.class, 10, 3,700, 100);
        initAnimal(Duck.class, 200, 4, 1,0.15);
        initAnimal(Caterpillar.class, 1000, 0, 0.01, 0);
    }
    private static void initAnimal(Class<?> animalClass, int maxPerLocation, int maxSpeed, double weight, double foodRequired) {
        ANIMAL_MAX_PER_LOCATION.put(animalClass, maxPerLocation);
        ANIMAL_MAX_SPEED.put(animalClass, maxSpeed);
        ANIMAL_WEIGHT.put(animalClass, weight);
        ANIMAL_FOOD_REQUIRED.put(animalClass, foodRequired);
    }
    private static void initializeEatProbabilities() {
        // Волк
        Map<Class<?>, Integer> wolfProbs = new ConcurrentHashMap<Class<?>, Integer>();
        wolfProbs.put(Horse.class, 10);
        wolfProbs.put(Deer.class, 15);
        wolfProbs.put(Rabbit.class, 60);
        wolfProbs.put(Mouse.class, 80);
        wolfProbs.put(Goat.class, 60);
        wolfProbs.put(Sheep.class, 70);
        wolfProbs.put(Boar.class, 15);
        wolfProbs.put(Buffalo.class, 10);
        wolfProbs.put(Duck.class, 40);
        wolfProbs.put(Wolf.class, 0);
        EAT_PROBABILITIES.put(Wolf.class, wolfProbs);

        Map<Class<?>, Integer> boaProbs = new ConcurrentHashMap<Class<?>, Integer>();
        boaProbs.put(Boa.class, 0);
        boaProbs.put(Fox.class, 15);
        boaProbs.put(Rabbit.class, 20);
        boaProbs.put(Mouse.class, 40);
        boaProbs.put(Duck.class, 10);
        EAT_PROBABILITIES.put(Boa.class, boaProbs);

        Map<Class<?>, Integer> foxProbs = new ConcurrentHashMap<Class<?>, Integer>();
        foxProbs.put(Rabbit.class, 70);
        foxProbs.put(Mouse.class, 90);
        foxProbs.put(Duck.class, 60);
        foxProbs.put(Caterpillar.class, 40);
        foxProbs.put(Fox.class, 0);
        EAT_PROBABILITIES.put(Fox.class, foxProbs);

        Map<Class<?>, Integer> bearProbs = new ConcurrentHashMap<Class<?>, Integer>();
        bearProbs.put(Boa.class, 80);
        bearProbs.put(Bear.class, 0);
        bearProbs.put(Horse.class, 40);
        bearProbs.put(Deer.class, 80);
        bearProbs.put(Rabbit.class, 80);
        bearProbs.put(Mouse.class, 90);
        bearProbs.put(Goat.class, 70);
        bearProbs.put(Boar.class, 50);
        bearProbs.put(Buffalo.class, 20);
        bearProbs.put(Duck.class, 10);
        bearProbs.put(Sheep.class, 70);
        EAT_PROBABILITIES.put(Bear.class, bearProbs);

        Map<Class<?>, Integer> eagleProbs = new ConcurrentHashMap<Class<?>, Integer>();
        eagleProbs.put(Fox.class, 10);
        eagleProbs.put(Eagle.class, 0);
        eagleProbs.put(Rabbit.class, 90);
        eagleProbs.put(Mouse.class, 90);
        eagleProbs.put(Duck.class, 80);
        EAT_PROBABILITIES.put(Eagle.class, eagleProbs);

        Map<Class<?>, Integer> duckProbs = new ConcurrentHashMap<Class<?>, Integer>();
        duckProbs.put(Caterpillar.class, 90);
        EAT_PROBABILITIES.put(Duck.class, duckProbs);
        }

        public static double getAnimalWeight(Class<?> animalClass) {
            return ANIMAL_WEIGHT.getOrDefault(animalClass, 10.0);
        }
        public static int getMaxPerLocation(Class<?> animalClass) {
            return ANIMAL_MAX_PER_LOCATION.getOrDefault(animalClass, 10);
        }
        public static int getMaxSpeed(Class<?> animalClass) {
            return ANIMAL_MAX_SPEED.getOrDefault(animalClass, 1);
        }
        public static double getFoodRequired(Class<?> animalClass) {
            return ANIMAL_FOOD_REQUIRED.getOrDefault(animalClass, 1.0);
        }
        public static Integer getEatProbability(Class<?> predatorClass, Class<?> preyClass) {
            Map<Class<?>, Integer> probs = EAT_PROBABILITIES.get(predatorClass);
            return probs != null ? probs.get(preyClass) : null;
        }
    }
