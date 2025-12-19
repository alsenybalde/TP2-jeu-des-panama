package panama.model;

import java.util.ArrayList;
import java.util.List;

public class Game {

    private final List<Die> dice;

    public Game() {
        dice = new ArrayList<>();
        for (int i = 0; i < 6; i++) {
            dice.add(new Die());
        }
    }

    public void rollDice() {
        dice.forEach(Die::roll);
    }

    public void lockDie(int index) {
        dice.get(index).lock();
    }

    public boolean isFinished() {
        return dice.stream().allMatch(Die::isLocked);
    }

    public int getScore() {
        return dice.stream().mapToInt(Die::getScoreValue).sum();
    }

    public List<Die> getDice() {
        return dice;
    }
}