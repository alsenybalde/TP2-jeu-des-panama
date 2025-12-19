package panama.model;

import java.util.Random;

public class Die {

    private int value;
    private boolean locked;
    private static final Random random = new Random();

    public Die() {
        roll();
        locked = false;
    }

    public void roll() {
        if (!locked) {
            value = random.nextInt(6) + 1;
        }
    }

    public int getValue() {
        return value;
    }

    public void lock() {
        locked = true;
    }

    public boolean isLocked() {
        return locked;
    }

    // règle Panama : 3 vaut 0
    public int getScoreValue() {
        return value == 3 ? 0 : value;
    }
}