package entity.predator;

import entity.Animal;

public class Boa extends Predator {
    public Boa() {
        super(Boa.class);
    }

    @Override
    protected Animal createOffspring() {
        return new Boa();
    }
    @Override
    public String toString() {
        return "🐍";
    }
}
