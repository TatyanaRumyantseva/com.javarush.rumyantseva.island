package entity.herbivore;

import config.Settings;
import entity.Animal;
import entity.Eatable;
import util.Random;

public class Boar extends Herbivore {

    public Boar() {
        super(Boar.class);
    }

    @Override
    protected Animal createOffspring() {
        return new Boar();
    }
    @Override
    public String toString() {
        return "🐗";
    }
}
