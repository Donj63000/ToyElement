package fr.valentin.powder.engine.world;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public final class WorldTest {
    @Test
    void paintCircle_shouldPaintSomething() {
        World w = new World(32, 32);
        w.fillBorder(CellType.WALL);

        w.paintCircle(16, 16, 4, CellType.SAND);

        int count = 0;
        for (byte id : w.rawTypes()) {
            if ((id & 0xFF) == (CellType.SAND.id & 0xFF)) count++;
        }

        assertTrue(count > 0);
    }
}

