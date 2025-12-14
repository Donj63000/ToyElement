package fr.valentin.powder.engine.world;

public enum CellType {
    EMPTY((byte) 0, "Vide", 0, 0xFF000000),
    WALL ((byte) 1, "Mur", 100, 0xFF4F4F4F),
    SAND ((byte) 2, "Sable", 3, 0xFFC2B280),
    WATER((byte) 3, "Eau", 2, 0xFF3A7BD5),
    SMOKE((byte) 4, "Fumée", 1, 0xFF777777);

    public final byte id;
    public final String displayName;
    public final int density;
    public final int argb;

    CellType(byte id, String displayName, int density, int argb) {
        this.id = id;
        this.displayName = displayName;
        this.density = density;
        this.argb = argb;
    }
}

