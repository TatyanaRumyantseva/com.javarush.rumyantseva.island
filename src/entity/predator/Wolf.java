package entity.predator;

import entity.Animal;

public class Wolf extends Predator {
    public Wolf() {
        super(Wolf.class);
    }

    @Override
    protected Animal createOffspring() {
        return new Wolf();
    }
    @Override
    public String toString() {
        return "🐺";
    }
}
