package fr.valentin.powder.engine.sim;

/**
 * Une règle = le "comportement" d'un matériau sur 1 tick.
 * Elle s'applique sur une cellule (index, x, y).
 */
public interface MaterialRule {
    void update(Simulation sim, int index, int x, int y);
}

