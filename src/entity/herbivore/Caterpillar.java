package entity.herbivore;

import entity.Animal;
import entity.Eatable;
import entity.Plant;

public class Caterpillar extends Herbivore  {

    public Caterpillar(){
        super(Caterpillar.class);
    }

    @Override
    protected Animal createOffspring() {
        return new Caterpillar();
    }
    @Override
    public String toString() {
        return "🐛";
    }
    @Override
    public boolean eat(Eatable food) {
        if (food instanceof Plant && food.isAlive()) {
            satiety += food.getWeight();
            food.die();
            return true;
        }
        return false;
    }
}
