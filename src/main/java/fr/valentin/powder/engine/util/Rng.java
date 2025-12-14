package fr.valentin.powder.engine.util;

/**
 * RNG rapide et déterministe (xorshift32).
 * Suffisant pour casser les artefacts de scan (gauche/droite).
 */
public final class Rng {
    private int state;

    public Rng(int seed) {
        this.state = (seed != 0) ? seed : 0x12345678;
    }

    public int nextInt() {
        int x = state;
        x ^= (x << 13);
        x ^= (x >>> 17);
        x ^= (x << 5);
        state = x;
        return x;
    }

    public boolean nextBoolean() {
        return (nextInt() & 1) == 0;
    }
}

