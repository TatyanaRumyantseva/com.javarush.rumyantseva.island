package entity.predator;

import entity.Animal;

public class Fox extends Predator {

    public Fox() {
        super(Fox.class);
    }

    @Override
    protected Animal createOffspring() {
        return new Fox();
    }
    @Override
    public String toString() {
        return "🦊";
    }


}
