package entity.herbivore;

import entity.Animal;
import entity.Eatable;

public class Rabbit extends Herbivore  {
    public Rabbit() {
        super(Rabbit.class);
    }

    @Override
    protected Animal createOffspring() {
        return new Rabbit();
    }
    @Override
    public String toString() {
        return "🐇";
    }
}
