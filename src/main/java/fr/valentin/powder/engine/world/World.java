package fr.valentin.powder.engine.world;

import java.util.Arrays;

/**
 * Grille "data-oriented" : une cellule = 1 octet d'ID matériau.
 * On gardera la POO pour l'architecture (règles, outils, UI),
 * mais pas pour "un objet par cellule".
 */
public final class World {
    private final int width;
    private final int height;
    private final byte[] typeId;

    public World(int width, int height) {
        if (width < 8 || height < 8) {
            throw new IllegalArgumentException("Monde trop petit: " + width + "x" + height);
        }
        this.width = width;
        this.height = height;
        this.typeId = new byte[width * height];
        clear(CellType.EMPTY);
    }

    public int width() { return width; }
    public int height() { return height; }
    public int size() { return typeId.length; }

    public byte[] rawTypes() {
        return typeId;
    }

    public void clear(CellType t) {
        Arrays.fill(typeId, t.id);
    }

    public void fillBorder(CellType t) {
        // haut / bas
        for (int x = 0; x < width; x++) {
            typeId[x] = t.id;
            typeId[x + (height - 1) * width] = t.id;
        }
        // gauche / droite
        for (int y = 0; y < height; y++) {
            typeId[0 + y * width] = t.id;
            typeId[(width - 1) + y * width] = t.id;
        }
    }

    public void set(int x, int y, CellType t) {
        if (!inBounds(x, y)) return;
        typeId[x + y * width] = t.id;
    }

    public boolean inBounds(int x, int y) {
        return x >= 0 && y >= 0 && x < width && y < height;
    }

    public void paintCircle(int cx, int cy, int radius, CellType t) {
        int r = Math.max(0, radius);
        int r2 = r * r;

        int minX = Math.max(1, cx - r);
        int maxX = Math.min(width - 2, cx + r);
        int minY = Math.max(1, cy - r);
        int maxY = Math.min(height - 2, cy + r);

        for (int y = minY; y <= maxY; y++) {
            int dy = y - cy;
            int dy2 = dy * dy;
            int row = y * width;
            for (int x = minX; x <= maxX; x++) {
                int dx = x - cx;
                if (dx * dx + dy2 <= r2) {
                    typeId[row + x] = t.id;
                }
            }
        }
    }
}

