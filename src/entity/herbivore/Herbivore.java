package entity.herbivore;

import entity.Animal;
import entity.Eatable;
import entity.Plant;
import util.Random;

public abstract class Herbivore extends Animal  {
    public Herbivore(Class<?> animalClass) {
        super(animalClass);
    }

    @Override
    public boolean eat(Eatable food) {
        if (!isAlive() || satiety >= foodRequired) {
            return false;
        }
        if (food instanceof Plant && food.isAlive()) {
            satiety += food.getWeight();
            food.die();
            if (satiety > foodRequired) {
                satiety = foodRequired;
            }
            return true;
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
