package com.example;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.HeadlessException;
import java.awt.Toolkit;
import java.util.Hashtable;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollBar;
import javax.swing.JSlider;
import javax.swing.JTextField;

public class Frame extends JFrame {

    public Frame() throws HeadlessException {
        Dimension size = Toolkit.getDefaultToolkit().getScreenSize();

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);
        setResizable(false);
        setUndecorated(true);
        setSize(size);
        setLocationRelativeTo(null);
        setTitle("Sierpiński triangle");
        init_canvas(size);
        setVisible(true);

    }

    private void init_canvas(Dimension size) {
        DrawCanvas canvas = new DrawCanvas();
        canvas.setSize(size);
        add(canvas);
    }
}
