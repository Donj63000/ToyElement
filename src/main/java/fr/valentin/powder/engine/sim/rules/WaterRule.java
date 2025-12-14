package fr.valentin.powder.engine.sim.rules;

import fr.valentin.powder.engine.sim.MaterialRule;
import fr.valentin.powder.engine.sim.Simulation;

public final class WaterRule implements MaterialRule {
    public static final WaterRule INSTANCE = new WaterRule();
    private WaterRule() {}

    @Override
    public void update(Simulation sim, int i, int x, int y) {
        int w = sim.width();

        int below = i + w;
        if (sim.trySwapIfLessDense(i, below)) {
            return;
        }

        // descente diagonale si ça se libère
        int dir = sim.randomDir();
        int diag1 = below + dir;
        if (sim.trySwapIfLessDense(i, diag1)) {
            return;
        }
        int diag2 = below - dir;
        if (sim.trySwapIfLessDense(i, diag2)) {
            return;
        }

        // sinon, écoulement latéral
        int side1 = i + dir;
        if (sim.trySwapIfLessDense(i, side1)) {
            return;
        }
        int side2 = i - dir;
        sim.trySwapIfLessDense(i, side2);
    }
}

