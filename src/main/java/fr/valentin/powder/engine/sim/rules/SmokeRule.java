package fr.valentin.powder.engine.sim.rules;

import fr.valentin.powder.engine.sim.MaterialRule;
import fr.valentin.powder.engine.sim.Simulation;

public final class SmokeRule implements MaterialRule {
    public static final SmokeRule INSTANCE = new SmokeRule();
    private SmokeRule() {}

    @Override
    public void update(Simulation sim, int i, int x, int y) {
        int w = sim.width();

        // Monter (inverse de la gravité) si possible
        int up = i - w;
        if (sim.trySwapIfLessDense(i, up)) {
            return;
        }

        // Diffusion / turbulence
        int dir = sim.randomDir();
        int upDiag1 = up + dir;
        if (sim.trySwapIfLessDense(i, upDiag1)) {
            return;
        }

        int side1 = i + dir;
        if (sim.trySwapIfLessDense(i, side1)) {
            return;
        }

        int upDiag2 = up - dir;
        sim.trySwapIfLessDense(i, upDiag2);
    }
}

