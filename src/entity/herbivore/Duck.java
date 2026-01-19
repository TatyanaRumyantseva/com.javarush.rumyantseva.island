package entity.herbivore;

import config.Settings;
import entity.Animal;
import entity.Eatable;
import entity.Plant;
import util.Random;

public class Duck extends Herbivore {

    public Duck() {
        super(Duck.class);
    }

    @Override
    public boolean eat(Eatable food) {
        if (food instanceof Plant && food.isAlive()) {
            satiety += food.getWeight();
            food.die();
            if (satiety > foodRequired) {
                satiety = foodRequired;
            }
            return true;
        }
        if (food instanceof Caterpillar && food.isAlive()) {
            Integer probability = Settings.getEatProbability(Duck.class, Caterpillar.class);

            if (probability != null && probability > 0 && Random.checkProbability(probability)) {
                satiety += food.getWeight();
                food.die();
                if (satiety > foodRequired) {
                    satiety = foodRequired;
                }
                return true;
            }
        }
        return false;
    }
    @Override
    protected Animal createOffspring() {
        return new Duck();
    }
    @Override
    public String toString() {
        return "🦆";
    }
}
