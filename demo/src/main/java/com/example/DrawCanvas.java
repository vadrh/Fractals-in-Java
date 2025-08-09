package com.example;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;
import java.awt.geom.AffineTransform;

import javax.swing.JPanel;

public class DrawCanvas extends JPanel implements MouseWheelListener {

    private final Fractal fractal = new FractalCanopy();
    private final int size = 1000;
    private double zoom = 1;

    public DrawCanvas() {
        addMouseWheelListener(this);
        setLayout(null);
    }

    @Override
    public void paint(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;

        super.paint(g2);
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        AffineTransform transform = g2.getTransform();
        transform.translate(getWidth() / 2, getHeight() / 2);
        transform.scale(zoom, zoom);
        transform.translate(-getWidth() / 2, -getHeight() / 2);
        g2.setTransform(transform);

        fractal.display(g2, size, this);
    }

    @Override
    public void mouseWheelMoved(MouseWheelEvent e) {
        int value = e.getWheelRotation();
        if (value < 0) {
            zoom *= 1.1;
        } else {
            zoom /= 1.1;
        }

        repaint();
    }
}
