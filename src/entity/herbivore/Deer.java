package entity.herbivore;

import entity.Animal;
import entity.Eatable;

public class Deer extends Herbivore {
    public Deer() {
        super(Deer.class);
    }

    @Override
    protected Animal createOffspring() {
        return new Deer();
    }
    @Override
    public String toString() {
        return "🦌";
    }
}
