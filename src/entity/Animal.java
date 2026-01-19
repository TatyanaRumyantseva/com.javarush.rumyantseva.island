package entity;

import config.Settings;

public abstract class Animal implements Eatable {

    protected double weight;
    protected boolean alive = true;
    protected double satiety;
    protected final double foodRequired;

    public Animal(Class<?> animalClass) {
        this.weight = Settings.getAnimalWeight(animalClass);
        this.foodRequired = Settings.getFoodRequired(animalClass);
        this.satiety = foodRequired / 2; // Начинаем с половины сытости
    }

    @Override
    public double getWeight() {
        return weight;
    }
    @Override
    public boolean isAlive() {
        return alive;
    }
    @Override
    public void die() {
        alive = false;
    }

    public abstract boolean eat(Eatable food);
    public abstract int[] chooseDirection();

    public void update() {
        if (!alive) return;
        satiety -= foodRequired * 0.1;
        if (satiety <= 0) {
            die();
        }
    }
    protected int getMaxSpeed() {
        return Settings.getMaxSpeed(getClass());
    }
      protected int getMaxPerLocation() {
        return Settings.getMaxPerLocation(getClass());
    }
    public double getSatiety() {
        return satiety;
    }
    public boolean isHungry() {
        return satiety < foodRequired * 0.5;
    }
    public boolean canReproduce() {
        return isAlive() && !isHungry();
    }

    public Animal reproduce(Animal partner) {
        if (!canReproduce() ||
                partner == null ||
                !partner.canReproduce() ||
                !partner.getClass().equals(getClass())) {
            return null;
        }
        Animal offspring = createOffspring();
        satiety -= foodRequired * 0.3;
        partner.satiety -= partner.foodRequired * 0.3;

        return offspring;
    }
    protected abstract Animal createOffspring();
}
