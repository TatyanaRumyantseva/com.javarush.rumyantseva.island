package repository;

import entity.Animal;
import entity.herbivore.*;
import entity.predator.*;

public class Fabric {
    public static Animal createAnimal(Class<? extends Animal> animalClass) {
        if (animalClass.equals(Wolf.class)) return new Wolf();
        if (animalClass.equals(Boa.class)) return new Boa();
        if (animalClass.equals(Fox.class)) return new Fox();
        if (animalClass.equals(Bear.class)) return new Bear();
        if (animalClass.equals(Eagle.class)) return new Eagle();

        if (animalClass.equals(Horse.class)) return new Horse();
        if (animalClass.equals(Deer.class)) return new Deer();
        if (animalClass.equals(Rabbit.class)) return new Rabbit();
        if (animalClass.equals(Mouse.class)) return new Mouse();
        if (animalClass.equals(Goat.class)) return new Goat();
        if (animalClass.equals(Sheep.class)) return new Sheep();
        if (animalClass.equals(Boar.class)) return new Boar();
        if (animalClass.equals(Buffalo.class)) return new Buffalo();
        if (animalClass.equals(Duck.class)) return new Duck();
        if (animalClass.equals(Caterpillar.class)) return new Caterpillar();

        throw new IllegalArgumentException("Unknown animal class: " + animalClass);
    }
}
