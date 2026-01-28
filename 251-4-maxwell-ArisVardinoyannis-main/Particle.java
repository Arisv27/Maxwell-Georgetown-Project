import java.awt.Color;

/**
 * A simple data class representing a particle in the simulation.
 * <p>
 * Each particle has a position (x, y), velocity (vx, vy), and a color
 * representing its temperature (red = hot, blue = cold).
 */
public class Particle {
    public double x, y;      // position
    public double vx, vy;    // velocity
    public Color color;      // particle color (red or blue)

    /**
     * Constructs a new Particle with position, velocity, and color.
     *
     * @param x starting x-coordinate
     * @param y starting y-coordinate
     * @param vx horizontal velocity
     * @param vy vertical velocity
     * @param color particle color
     */
    public Particle(double x, double y, double vx, double vy, Color color) {
        this.x = x;
        this.y = y;
        this.vx = vx;
        this.vy = vy;
        this.color = color;
    }
}
