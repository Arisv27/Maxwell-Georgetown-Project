import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

/**
 * The main panel where the simulation runs.
 * <p>
 * Handles animation, user interaction, particle updates,
 * wall/door rendering, and temperature display.
 */
public class PlayAreaPanel extends JPanel {
    private boolean doorOpen = false;
    private java.util.List<Particle> particles = new ArrayList<>();
    private javax.swing.Timer timer;

    /**
     * Constructs the play area and sets up mouse input and animation.
     */
    public PlayAreaPanel() {
        setBackground(Color.WHITE);

        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                doorOpen = true;
                repaint();
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                doorOpen = false;
                repaint();
            }
        });

        // delay adding particles until panel has valid size
        javax.swing.SwingUtilities.invokeLater(this::addParticles);

        timer = new javax.swing.Timer(16, e -> updateParticles());
        timer.start();
    }

    /**
     * Clears all particles and resets the simulation
     * to the initial state with four starting particles.
     */
    public void reset() {
        particles.clear();
        addParticles();
        repaint();
    }

    /**
     * Adds exactly four new particles to the play area.
     * One hot and one cold particle are placed in each chamber.
     */
    public void addParticles() {
        int panelWidth = getWidth();
        int panelHeight = getHeight();
        Random rand = new Random();

        particles.add(makeSpecificParticle(rand, panelWidth / 4, panelHeight, true));
        particles.add(makeSpecificParticle(rand, panelWidth / 4, panelHeight, false));
        particles.add(makeSpecificParticle(rand, 3 * panelWidth / 4, panelHeight, true));
        particles.add(makeSpecificParticle(rand, 3 * panelWidth / 4, panelHeight, false));
    }

    /**
     * Creates a single particle with randomized direction and speed.
     *
     * @param rand random number generator
     * @param x horizontal position of the particle
     * @param h panel height for safe vertical placement
     * @param hot true if the particle is hot (red), false if cold (blue)
     * @return a new particle with the specified properties
     */
    private Particle makeSpecificParticle(Random rand, int x, int h, boolean hot) {
        double speed = hot ? 4 + rand.nextDouble() * 2 : 2 + rand.nextDouble() * 2;
        double angle = rand.nextDouble() * 2 * Math.PI;
        double vx = speed * Math.cos(angle);
        double vy = speed * Math.sin(angle);
        Color color = hot ? Color.RED : Color.BLUE;

        int y = rand.nextInt(Math.max(h - 20, 1)) + 10;
        return new Particle(x, y, vx, vy, color);
    }

    /**
     * Updates the position of all particles and handles collisions.
     * Particles bounce off walls and the door, and can pass through
     * the door only if it's open and they are within the door zone.
     */
    private void updateParticles() {
        int panelWidth = getWidth();
        int panelHeight = getHeight();
        int wallX = panelWidth / 2;
        int doorHeight = panelHeight / 3;
        int doorY = panelHeight / 3;

        for (Particle p : particles) {
            p.x += p.vx;
            p.y += p.vy;

            if (p.y <= 0 || p.y >= panelHeight) p.vy = -p.vy;
            if (p.x <= 0 || p.x >= panelWidth) p.vx = -p.vx;

            boolean hitsWall = false;

            if (p.vx > 0 && p.x < wallX && p.x + p.vx >= wallX) hitsWall = true;
            if (p.vx < 0 && p.x > wallX && p.x + p.vx <= wallX) hitsWall = true;

            if (hitsWall) {
                if (!(doorOpen && p.y >= doorY && p.y <= doorY + doorHeight)) {
                    p.vx = -p.vx;
                }
            }
        }

        repaint();
    }

    /**
     * Paints the wall, particles, door state, and temperature displays.
     *
     * @param g the graphics context used for painting
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int panelWidth = getWidth();
        int panelHeight = getHeight();
        int wallX = panelWidth / 2;
        int doorHeight = panelHeight / 3;
        int doorY = panelHeight / 3;

        // wall and door
        if (doorOpen) {
            g.setColor(Color.BLACK);
            g.drawLine(wallX, 0, wallX, doorY);
            g.drawLine(wallX, doorY + doorHeight, wallX, panelHeight);
            g.setColor(Color.GREEN);
            g.drawLine(wallX, doorY, wallX, doorY + doorHeight);
        } else {
            g.setColor(Color.BLACK);
            g.drawLine(wallX, 0, wallX, panelHeight);
        }

        // particles
        for (Particle p : particles) {
            g.setColor(p.color);
            g.fillOval((int) p.x - 5, (int) p.y - 5, 10, 10);
        }

        // temperature calculations
        double tempLeft = 0, tempRight = 0;
        int countLeft = 0, countRight = 0;

        for (Particle p : particles) {
            double speedSq = p.vx * p.vx + p.vy * p.vy;
            if (p.x < wallX) {
                tempLeft += speedSq;
                countLeft++;
            } else {
                tempRight += speedSq;
                countRight++;
            }
        }

        String tLeft = "Temp: " + (countLeft == 0 ? "0.00" : String.format("%.2f", tempLeft / countLeft));
        String tRight = "Temp: " + (countRight == 0 ? "0.00" : String.format("%.2f", tempRight / countRight));

        g.setColor(Color.BLACK);
        g.drawString(tLeft, 20, 20);
        g.drawString(tRight, panelWidth - 100, 20);
    }
}
