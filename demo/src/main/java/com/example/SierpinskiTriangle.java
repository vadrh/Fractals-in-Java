package com.example;

import java.awt.Graphics2D;

import java.awt.Polygon;

import java.awt.Color;

public class SierpinskiTriangle implements Fractal {

    private static final double SQRT_3_DIV_2 = Math.sqrt(3) / 2;

    @Override
    public void display(Graphics2D g2, int size, DrawCanvas canvas) {
        g2.setColor(Color.BLACK);

        size = (int) Math.pow(2, (int) Math.round(Math.log(size) / Math.log(2)));

        int x = (int) (canvas.getWidth() / 2 - size / 2), y = (int) ((int) (size / 2 * SQRT_3_DIV_2) + canvas.getHeight() / 2);

        paintTriangles(x, y, size, g2);
    }

    private void paintTriangles(int x, int y, int size, Graphics2D g2) {
        if (size <= 3) {
            return;
        }

        int height = (int) (size * SQRT_3_DIV_2);
        int newSize = size / 2;

        Polygon triangle = new Polygon();

        triangle.npoints = 3;

        triangle.xpoints = new int[3];
        triangle.ypoints = new int[3];

        triangle.xpoints[0] = x;
        triangle.ypoints[0] = y;

        triangle.xpoints[1] = x + size;
        triangle.ypoints[1] = y;

        triangle.xpoints[2] = x + newSize;
        triangle.ypoints[2] = y - height;

        paintTriangles(x, y, newSize, g2);
        paintTriangles(x + newSize, y, newSize, g2);
        paintTriangles(x + newSize / 2, y - height / 2, newSize, g2);
        g2.draw(triangle);

    }

}
