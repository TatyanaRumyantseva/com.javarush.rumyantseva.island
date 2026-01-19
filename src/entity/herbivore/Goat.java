package entity.herbivore;

import entity.Animal;
import entity.Eatable;

public class Goat extends Herbivore {
    public Goat() {
        super(Goat.class);
    }

    @Override
    protected Animal createOffspring() {
        return new Goat();
    }
    @Override
    public String toString() {
        return "🐐";
    }
}
