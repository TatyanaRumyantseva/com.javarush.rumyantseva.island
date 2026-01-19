package util;


import java.util.concurrent.ThreadLocalRandom;

public final class Random {

    public static boolean checkProbability(int probabilityPercentage) {
        return ThreadLocalRandom.current().nextInt(100) < probabilityPercentage;
    }

    public static boolean checkEatProbability(Class<?> predatorClass, Class<?> preyClass) {
        Integer probability = config.Settings.getEatProbability(predatorClass, preyClass);
        if (probability == null || probability == 0) {
            return false;
        }
        return checkProbability(probability);
    }
    public static int getRandomInt(int min, int max) {
        return ThreadLocalRandom.current().nextInt(min, max + 1);
    }
}
