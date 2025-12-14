package fr.valentin.powder.desktop.ui;

import javax.swing.JPanel;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferInt;

public final class GamePanel extends JPanel {
    private BufferedImage front;
    private BufferedImage back;
    private final int scale;

    public GamePanel(int width, int height, int scale) {
        this.scale = Math.max(1, scale);
        this.front = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        this.back = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);

        setPreferredSize(new Dimension(width * this.scale, height * this.scale));
        setFocusable(true);
        setDoubleBuffered(true);
    }

    public int[] backPixels() {
        return ((DataBufferInt) back.getRaster().getDataBuffer()).getData();
    }

    public void swapBuffers() {
        BufferedImage tmp = front;
        front = back;
        back = tmp;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
        g2.drawImage(front, 0, 0, front.getWidth() * scale, front.getHeight() * scale, null);
    }
}

