package fr.valentin.powder.engine.sim.rules;

import fr.valentin.powder.engine.sim.MaterialRule;
import fr.valentin.powder.engine.sim.Simulation;

public final class SandRule implements MaterialRule {
    public static final SandRule INSTANCE = new SandRule();
    private SandRule() {}

    @Override
    public void update(Simulation sim, int i, int x, int y) {
        int w = sim.width();

        // indices voisins "gravité"
        int below = i + w;

        // tomber (et remplacer eau/fumée/air si densité plus faible)
        if (sim.trySwapIfLessDense(i, below)) {
            return;
        }

        // glisser en diagonale
        int dir = sim.randomDir();
        int diag1 = below + dir;
        if (sim.trySwapIfLessDense(i, diag1)) {
            return;
        }

        int diag2 = below - dir;
        sim.trySwapIfLessDense(i, diag2);
    }
}

