package entity.predator;

import entity.Animal;
import entity.Eatable;
import util.Random;

public abstract class Predator extends Animal {


        public Predator(Class<?> animalClass) {
            super(animalClass);
        }

    @Override
    public boolean eat(Eatable food) {
        if (!isAlive() || satiety >= foodRequired) {
            return false;
        }
        if (food instanceof Animal && food != this && food.isAlive()) {
            Animal prey = (Animal) food;
            boolean canEat = Random.checkEatProbability(getClass(), prey.getClass());
            if (canEat) {
                satiety += prey.getWeight();
                prey.die();
                if (satiety > foodRequired) {
                    satiety = foodRequired;
                }
                return true;
            }
        }
        return false;
    }
    @Override
    public int[] chooseDirection() {
            int maxSpeed = getMaxSpeed();
            int dx = Random.getRandomInt(-maxSpeed, maxSpeed);
            int dy = Random.getRandomInt(-maxSpeed, maxSpeed);
            return new int[]{dx, dy};
        }
    }
