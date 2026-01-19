package entity.herbivore;

import entity.Animal;
import entity.Eatable;
import util.Random;

public class Buffalo extends Herbivore {

    public Buffalo() {
        super(Buffalo.class);
    }

    @Override
    protected Animal createOffspring() {
        return new Buffalo();
    }
    @Override
    public String toString() {
        return "🐃";
    }
}
