package battleship;

import java.util.Random;

public class RandomNumberGenerator {
    private final Random random = new Random();

    public int nextInt(int bound) {
        return random.nextInt(bound);
    }

    public boolean nextBoolean() {
        return random.nextBoolean();
    }
}