package com.example;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.awt.geom.Point2D;
import java.util.Hashtable;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSlider;

public class FractalCanopy implements Fractal {

    private static final double MAX_DEPTH = 18;

    private static double leftAngle = 70;
    private static double rightAngle = 70;
    private static double leftRatio = 0.7;
    private static double rightRatio = 0.7;
    private static double width = 5;
    private boolean was_init = false;

    @Override
    public void display(Graphics2D g2, int size, DrawCanvas canvas) {
        if (!was_init) {
            add_sliders(canvas);
            was_init = true;
        }

        int x = canvas.getWidth() / 2;
        int y = canvas.getHeight();

        int length = canvas.getHeight() / 4;
        g2.setColor(Color.BLACK);

        int startDepth = 0;

        int dx = 0;
        int dy = -length;

        canopy(x, y, dx, dy, Math.toRadians(leftAngle), Math.toRadians(rightAngle), width, leftRatio, rightRatio, g2, startDepth);
    }

    private void canopy(int x, int y, int dx, int dy, double leftAngle, double rightAngle, double width, double leftRatio, double rightRatio, Graphics2D g2, int depth) {

        if (MAX_DEPTH < depth++) {
            return;
        }
        int x2 = x + dx, y2 = y + dy;
        g2.setStroke(new BasicStroke((float) width));
        g2.drawLine(x, y, x2, y2);

        AffineTransform transform = new AffineTransform();
        transform.rotate(-leftAngle);
        Point2D point1 = transform.transform(new Point2D.Double(dx * leftRatio, dy * leftRatio), null);
        canopy(x2, y2, (int) point1.getX(), (int) point1.getY(), leftAngle, rightAngle, width * leftRatio, leftRatio, rightRatio, g2, depth);

        transform = new AffineTransform();
        transform.rotate(rightAngle);
        Point2D point2 = transform.transform(new Point2D.Double(dx * rightRatio, dy * rightRatio), null);
        canopy(x2, y2, (int) point2.getX(), (int) point2.getY(), leftAngle, rightAngle, width * rightRatio, leftRatio, rightRatio, g2, depth);
    }

    private void add_sliders(DrawCanvas canvas) {

        int gapSize = 20;
        int x = gapSize, y = 20;
        JSlider leftDegreeBar = createSettingSlider(x, y, 0, 360);
        leftDegreeBar.addChangeListener((e)
                -> {
            leftAngle = leftDegreeBar.getValue() * 3.6;
            System.out.println(leftAngle);
            canvas.repaint();
        });
        addJLabelUnder(leftDegreeBar, "Left Degree bar", canvas);

        x = gapSize + leftDegreeBar.getX() + leftDegreeBar.getWidth();
        JSlider rightDegreeBar = createSettingSlider(x, y, 0, 360);
        rightDegreeBar.addChangeListener((e)
                -> {
            rightAngle = rightDegreeBar.getValue() * 3.6;
            System.out.println(rightAngle);
            canvas.repaint();
        });
        addJLabelUnder(rightDegreeBar, "Right Degree bar", canvas);

        x = gapSize + rightDegreeBar.getX() + rightDegreeBar.getWidth();
        JSlider leftRatioBar = createSettingSlider(x, y, 0, 1);
        leftRatioBar.addChangeListener((e)
                -> {
            leftRatio = (double) leftRatioBar.getValue() / 100;
            System.out.println(leftRatio);
            canvas.repaint();
        });
        addJLabelUnder(leftRatioBar, "Left Ratio bar", canvas);

        x = gapSize + leftRatioBar.getX() + leftRatioBar.getWidth();
        JSlider rightRatioBar = createSettingSlider(x, y, 0, 1);
        rightRatioBar.addChangeListener((e)
                -> {
            rightRatio = (double) rightRatioBar.getValue() / 100;
            System.out.println(rightRatio);
            canvas.repaint();
        });
        addJLabelUnder(rightRatioBar, "Right Ratio bar", canvas);

        x = gapSize + rightRatioBar.getX() + rightRatioBar.getWidth();
        JSlider widthBar = createSettingSlider(x, y, 0, 50);
        widthBar.addChangeListener((e)
                -> {
            width = (double) widthBar.getValue() / 2;
            System.out.println(width);
            canvas.repaint();
        });
        addJLabelUnder(widthBar, "Tree Width bar", canvas);

        canvas.add(leftDegreeBar);
        canvas.add(rightDegreeBar);
        canvas.add(leftRatioBar);
        canvas.add(rightRatioBar);
        canvas.add(widthBar);
    }

    private void addJLabelUnder(JSlider slider, String name, JPanel to) {
        JLabel label = new JLabel(name, JLabel.CENTER);
        int width = 200, height = 50;
        int x = slider.getX() + slider.getWidth() / 2 - width / 2;
        int y = slider.getY() + slider.getHeight() / 2 + height / 2;

        label.setBounds(x, y, width, height);
        to.add(label);
    }

    private JSlider createSettingSlider(int x, int y, double min, double max) {
        JSlider bar = new JSlider();
        int width = 200, height = 50;
        bar.setBounds(x, y, width, height);
        bar.setMinimum(0);
        bar.setMaximum(100);
        bar.setMinorTickSpacing(5);
        bar.setMajorTickSpacing(10);

        Hashtable position = new Hashtable();
        int key = 0;
        double dx = (max - min) / 4;
        for (double i = min; i <= max; i += dx) {
            position.put(key, new JLabel(Double.toString(i)));
            key += 25;
        }

        bar.setLabelTable(position);

        bar.setPaintTicks(true);
        bar.setPaintLabels(true);
        return bar;
    }

}
