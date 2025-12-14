package fr.valentin.powder.engine.render;

import fr.valentin.powder.engine.world.CellType;
import fr.valentin.powder.engine.world.World;

import java.util.Arrays;

public final class WorldRenderer {
    private final World world;
    private final int[] colorById = new int[256];

    public WorldRenderer(World world) {
        this.world = world;
        Arrays.fill(colorById, 0xFFFF00FF); // magenta = "id inconnu"
        for (CellType t : CellType.values()) {
            colorById[t.id & 0xFF] = t.argb;
        }
    }

    public void render(int[] argbPixels) {
        if (argbPixels.length != world.size()) {
            throw new IllegalArgumentException("Buffer pixels invalide: " + argbPixels.length +
                    " (attendu: " + world.size() + ")");
        }

        byte[] types = world.rawTypes();
        for (int i = 0; i < types.length; i++) {
            argbPixels[i] = colorById[types[i] & 0xFF];
        }
    }
}

