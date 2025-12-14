package fr.valentin.powder.engine;

import fr.valentin.powder.engine.render.WorldRenderer;
import fr.valentin.powder.engine.sim.Simulation;
import fr.valentin.powder.engine.world.CellType;
import fr.valentin.powder.engine.world.World;
import fr.valentin.powder.engine.world.WorldConfig;

public final class PowderGame {
    private final World world;
    private final Simulation simulation;
    private final WorldRenderer renderer;

    public PowderGame(WorldConfig config) {
        this.world = new World(config.width(), config.height());
        this.simulation = new Simulation(world);
        this.renderer = new WorldRenderer(world);

        // Bordures solides pour éviter de "sortir" et pour un cadre visuel.
        world.fillBorder(CellType.WALL);
    }

    public int width() {
        return world.width();
    }

    public int height() {
        return world.height();
    }

    public void update() {
        simulation.step();
    }

    public void render(int[] argbPixels) {
        renderer.render(argbPixels);
    }

    public void paintCircle(int cx, int cy, int radius, CellType type) {
        world.paintCircle(cx, cy, radius, type);
    }

    public void clear() {
        world.clear(CellType.EMPTY);
        world.fillBorder(CellType.WALL);
    }
}

