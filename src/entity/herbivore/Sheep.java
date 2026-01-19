package entity.herbivore;

import entity.Animal;
import entity.Eatable;

public class Sheep extends Herbivore {
    public Sheep() {
        super(Sheep.class);
    }

    @Override
    protected Animal createOffspring() {
        return new Sheep();
    }
    @Override
    public String toString() {
        return "🐑";
    }

}
