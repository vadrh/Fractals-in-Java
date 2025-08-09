package com.example;

import java.awt.Color;
import java.awt.Graphics2D;

public class SierpinskiCarpet implements Fractal {

    @Override
    public void display(Graphics2D g2, int size, DrawCanvas canvas) {
        g2.setColor(Color.red);

        size = (int) Math.pow(3, (int) Math.round(Math.log(size) / Math.log(3)));

        int x = (int) (canvas.getWidth() / 2 - size / 2), y = (int) (canvas.getHeight() / 2 - size / 2);

        g2.fillRect(x, y, size, size);

        g2.setColor(Color.white);

        paintCarpet(x, y, size, g2);
    }

    private void paintCarpet(int x, int y, int size, Graphics2D g2) {
        if (size <= 1) {
            return;
        }

        int newSize = size / 3;

        int x2 = x + newSize;
        int y2 = y + newSize;

        int x3 = x2 + newSize;
        int y3 = y2 + newSize;

        paintCarpet(x, y, newSize, g2);
        paintCarpet(x2, y, newSize, g2);
        paintCarpet(x3, y, newSize, g2);

        paintCarpet(x, y2, newSize, g2);
        paintCarpet(x3, y2, newSize, g2);

        paintCarpet(x, y3, newSize, g2);
        paintCarpet(x2, y3, newSize, g2);
        paintCarpet(x3, y3, newSize, g2);

        g2.fillRect(x + newSize, y + newSize, newSize, newSize);

    }

}
