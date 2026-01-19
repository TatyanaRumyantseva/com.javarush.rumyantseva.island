package entity.predator;

import entity.Animal;

public class Eagle extends Predator {
    public Eagle() {
        super(Eagle.class);
    }

    @Override
    protected Animal createOffspring() {
        return new Eagle();
    }
    @Override
    public String toString() {
        return "🦅";
    }
}
