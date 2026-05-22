package com.github.amsdec.bowling;

public class Game {

    private final int[] rolls = new int[21];

    private int currentRoll = 0;

    public void roll(final int i) {
        this.rolls[this.currentRoll++] = i;
    }

    public int score() {
        int score = 0;
        int roll = 0;

        for (int i = 0; i < 10; i++) {
            if (this.isStrike(roll)) {
                score += 10 + this.nextTwoRolls(roll);
                roll++;
            } else {
                if (this.isSpare(roll)) {
                    score += 10 + this.nextRoll(roll);
                } else {
                    score += this.twoRollsInFrame(roll);
                }
                roll += 2;
            }
        }

        return score;
    }

    private int nextRoll(final int roll) {
        return this.rolls[roll + 2];
    }

    private int nextTwoRolls(final int roll) {
        return this.rolls[roll + 1] + this.nextRoll(roll);
    }

    private boolean isStrike(final int roll) {
        return this.rolls[roll] == 10;
    }

    private boolean isSpare(final int roll) {
        return this.twoRollsInFrame(roll) == 10;
    }

    private int twoRollsInFrame(final int roll) {
        return this.rolls[roll] + this.rolls[roll + 1];
    }
}
