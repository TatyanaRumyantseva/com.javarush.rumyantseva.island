package entity.herbivore;

import entity.Animal;
import entity.Eatable;

public class Mouse extends Herbivore {
    public Mouse() {
        super(Mouse.class);
    }

    @Override
    protected Animal createOffspring() {
        return new Mouse();
    }
    @Override
    public String toString() {
        return "🐁";
    }
}
