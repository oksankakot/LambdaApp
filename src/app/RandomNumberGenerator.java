package app;

import java.util.Random;

class RandomNumberGenerator {

    public static int generateRandomNumber(int min, int max) {
        Random random = new Random();
        // Формула для получения числа в диапазоне [min, max]
        return random.nextInt((max - min) + 1) + min;
    }
}
