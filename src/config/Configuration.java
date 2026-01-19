package config;

public interface Configuration {

    interface Multithreading {
        Integer CORE_POOL_SIZE = 3;
    }

    interface AnimalRandomCount {
        Integer MIN_RANDOM_ANIMAL_COUNT = 1;
        Integer MAX_RANDOM_ANIMAL_COUNT = 100;
    }

}
