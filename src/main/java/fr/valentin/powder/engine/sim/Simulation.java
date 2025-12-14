package fr.valentin.powder.engine.sim;

import fr.valentin.powder.engine.sim.rules.SandRule;
import fr.valentin.powder.engine.sim.rules.SmokeRule;
import fr.valentin.powder.engine.sim.rules.WaterRule;
import fr.valentin.powder.engine.util.Rng;
import fr.valentin.powder.engine.world.CellType;
import fr.valentin.powder.engine.world.World;

public final class Simulation {
    private final World world;
    private final byte[] types;

    private final MaterialRule[] rulesById = new MaterialRule[256];
    private final int[] densityById = new int[256];

    // anti "double update" (un même tick)
    private final int[] updatedAtTick;
    private int tick = 0;
    private boolean leftToRight = true;

    private final Rng rng = new Rng(0xC0FFEE42);

    public Simulation(World world) {
        this.world = world;
        this.types = world.rawTypes();
        this.updatedAtTick = new int[world.size()];

        // tables id -> densité / règle
        for (CellType t : CellType.values()) {
            densityById[t.id & 0xFF] = t.density;
        }

        rulesById[CellType.SAND.id & 0xFF] = SandRule.INSTANCE;
        rulesById[CellType.WATER.id & 0xFF] = WaterRule.INSTANCE;
        rulesById[CellType.SMOKE.id & 0xFF] = SmokeRule.INSTANCE;
    }

    public int width() {
        return world.width();
    }

    public int height() {
        return world.height();
    }

    public int density(byte id) {
        return densityById[id & 0xFF];
    }

    public boolean trySwapIfLessDense(int from, int to) {
        byte moving = types[from];
        byte target = types[to];

        if (density(target) < density(moving)) {
            types[to] = moving;
            types[from] = target;
            updatedAtTick[to] = tick; // empêche un 2e mouvement le même tick
            return true;
        }
        return false;
    }

    public int randomDir() {
        return rng.nextBoolean() ? 1 : -1;
    }

    public void step() {
        tick++;
        leftToRight = !leftToRight;

        int w = world.width();
        int h = world.height();

        for (int y = h - 2; y >= 1; y--) { // on évite la bordure
            if (leftToRight) {
                for (int x = 1; x < w - 1; x++) {
                    updateOne(x, y, w);
                }
            } else {
                for (int x = w - 2; x >= 1; x--) {
                    updateOne(x, y, w);
                }
            }
        }
    }

    private void updateOne(int x, int y, int w) {
        int i = x + y * w;
        if (updatedAtTick[i] == tick) {
            return;
        }

        byte id = types[i];
        MaterialRule rule = rulesById[id & 0xFF];
        if (rule != null) {
            rule.update(this, i, x, y);
        }
        updatedAtTick[i] = tick;
    }
}

