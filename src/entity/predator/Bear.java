package entity.predator;

import entity.Animal;

public class Bear extends Predator {
    public Bear() {
        super(Bear.class);
    }

    @Override
    protected Animal createOffspring() {
        return new Bear();
    }
    @Override
    public String toString() {
        return "🐻";
    }
}
