package entity.herbivore;

import entity.Animal;
import entity.Eatable;

public class Horse extends Herbivore  {
    public Horse() {
        super(Horse.class);
    }

    @Override
    protected Animal createOffspring() {
        return new Horse();
    }
    @Override
    public String toString() {
        return "🐎";
    }
}
