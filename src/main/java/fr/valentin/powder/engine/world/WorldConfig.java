package fr.valentin.powder.engine.world;

public record WorldConfig(int width, int height) {
    public static WorldConfig defaultConfig() {
        // Résolution simulation (pas la taille fenêtre). Ajustable plus tard.
        return new WorldConfig(320, 180);
    }
}

