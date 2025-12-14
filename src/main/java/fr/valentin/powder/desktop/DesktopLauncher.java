package fr.valentin.powder.desktop;

import fr.valentin.powder.desktop.ui.SwingWindow;
import fr.valentin.powder.engine.PowderGame;
import fr.valentin.powder.engine.world.WorldConfig;

import javax.swing.SwingUtilities;

public final class DesktopLauncher {
    private DesktopLauncher() {}

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            WorldConfig config = WorldConfig.defaultConfig();
            PowderGame game = new PowderGame(config);

            // Échelle d'affichage (pixel art agrandi)
            int scale = 4;
            new SwingWindow(game, scale).show();
        });
    }
}

