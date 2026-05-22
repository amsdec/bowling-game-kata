package com.github.amsdec.bowling;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class BowlingGameTest {

    private Game game;

    @BeforeEach
    void setUp() {
        this.game = new Game();
    }

    @Test
    void gutterGame() {
        this.rollMany(20, 0);

        assertEquals(0, this.game.score());
    }

    @Test
    void allOnes() {
        this.rollMany(20, 1);

        assertEquals(20, this.game.score());
    }

    @Test
    void oneSpare() {
        this.spare();
        this.game.roll(3);
        this.rollMany(17, 0);

        assertEquals(16, this.game.score());
    }

    @Test
    void oneStrike() {
        this.strike();
        this.game.roll(3);
        this.game.roll(4);
        this.rollMany(16, 0);

        assertEquals(24, this.game.score());
    }

    @Test
    void perfectGame() {
        this.rollMany(12, 10);

        assertEquals(300, this.game.score());
    }

    private void rollMany(final int n, final int pins) {
        for (int i = 0; i < n; i++) {
            this.game.roll(pins);
        }
    }

    public void spare() {
        this.rollMany(2, 5);
    }

    public void strike() {
        this.game.roll(10);
    }
}
