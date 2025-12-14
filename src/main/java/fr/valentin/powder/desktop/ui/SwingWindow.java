package fr.valentin.powder.desktop.ui;

import fr.valentin.powder.engine.PowderGame;
import fr.valentin.powder.engine.world.CellType;

import javax.swing.JFrame;
import javax.swing.Timer;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;

public final class SwingWindow {
    private final PowderGame game;
    private final int scale;

    private JFrame frame;
    private GamePanel panel;
    private Timer timer;

    private boolean paused = false;
    private CellType selected = CellType.SAND;
    private int brushRadius = 6;

    public SwingWindow(PowderGame game, int scale) {
        this.game = game;
        this.scale = Math.max(1, scale);
    }

    public void show() {
        frame = new JFrame(title());
        panel = new GamePanel(game.width(), game.height(), scale);

        frame.setContentPane(panel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);

        installInput();

        // Boucle simple : update + rendu à ~60 Hz (Timer Swing => sur le thread UI)
        timer = new Timer(16, e -> tick());
        timer.setCoalesce(true);
        timer.start();

        frame.setVisible(true);
        panel.requestFocusInWindow();
    }

    private void tick() {
        if (!paused) {
            game.update();
        }

        game.render(panel.backPixels());
        panel.swapBuffers();
        panel.repaint();

        // Mettre le titre à jour de temps en temps serait possible, mais on garde simple.
    }

    private String title() {
        return "Powder Sandbox — Java (proto) | " +
                "Matériau: " + selected.displayName +
                " | Rayon: " + brushRadius +
                (paused ? " | PAUSE" : "");
    }

    private void refreshTitle() {
        if (frame != null) {
            frame.setTitle(title());
        }
    }

    private void installInput() {
        // Souris : peindre (gauche = matériau, droite = gomme)
        MouseAdapter mouse = new MouseAdapter() {
            private void paint(MouseEvent e) {
                int gx = e.getX() / scale;
                int gy = e.getY() / scale;

                if (gx < 0 || gy < 0 || gx >= game.width() || gy >= game.height()) {
                    return;
                }

                if ((e.getModifiersEx() & MouseEvent.BUTTON3_DOWN_MASK) != 0) {
                    game.paintCircle(gx, gy, brushRadius, CellType.EMPTY);
                } else {
                    game.paintCircle(gx, gy, brushRadius, selected);
                }
            }

            @Override
            public void mousePressed(MouseEvent e) {
                paint(e);
            }

            @Override
            public void mouseDragged(MouseEvent e) {
                paint(e);
            }

            @Override
            public void mouseWheelMoved(MouseWheelEvent e) {
                int rot = e.getWheelRotation();
                brushRadius = clamp(brushRadius + rot, 1, 64);
                refreshTitle();
            }
        };
        panel.addMouseListener(mouse);
        panel.addMouseMotionListener(mouse);
        panel.addMouseWheelListener(mouse);

        // Clavier : sélection matériaux + commandes
        panel.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_1 -> selected = CellType.SAND;
                    case KeyEvent.VK_2 -> selected = CellType.WATER;
                    case KeyEvent.VK_3 -> selected = CellType.WALL;
                    case KeyEvent.VK_4 -> selected = CellType.SMOKE;

                    case KeyEvent.VK_SPACE -> paused = !paused;
                    case KeyEvent.VK_C -> game.clear();

                    case KeyEvent.VK_OPEN_BRACKET -> brushRadius = clamp(brushRadius - 1, 1, 64);
                    case KeyEvent.VK_CLOSE_BRACKET -> brushRadius = clamp(brushRadius + 1, 1, 64);
                    default -> { /* ignore */ }
                }
                refreshTitle();
            }
        });

        refreshTitle();
    }

    private static int clamp(int v, int min, int max) {
        return Math.max(min, Math.min(max, v));
    }
}

