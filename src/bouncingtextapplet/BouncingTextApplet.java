/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bouncingtextapplet;

import java.applet.Applet;
import java.awt.Color;
import java.awt.Graphics;

public class BouncingTextApplet extends Applet implements Runnable {
    private String text = "Hello i am Meseret!";
    private int x = 0;
    private int y = 100;
    private Thread thread;

    @Override
    public void init() {
        setSize(400, 200);          // Applet size
        setBackground(Color.BLACK); // Background color
    }

    @Override
    public void start() {
        thread = new Thread(this);
        thread.start();
    }

    @Override
    public void stop() {
        thread = null; // Stop the thread
    }

    @Override
    public void run() {
        while (thread != null) {
            x += 10;  // Move text
            if (x > getWidth()) {
                x = 0; // Reset when reaching edge
            }
            repaint(); // Redraw
            try {
                Thread.sleep(100); // Delay 100ms
            } catch (InterruptedException e) {
                // Ignore
            }
        }
    }

    @Override
    public void paint(Graphics g) {
        g.setColor(Color.CYAN);
        g.drawString(text, x, y);
    }
}
