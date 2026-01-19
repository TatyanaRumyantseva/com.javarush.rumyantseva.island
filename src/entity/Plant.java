package entity;

public class Plant implements Eatable{

    private static final double WEIGHT = 1.0;
    private boolean alive = true;

    @Override
    public double getWeight() {
        return WEIGHT;
    }
    @Override
    public boolean isAlive() {
        return alive;
    }
    @Override
    public void die() {
        alive = false;
    }
    @Override
    public String toString() {
        return "🌿";
    }
}
