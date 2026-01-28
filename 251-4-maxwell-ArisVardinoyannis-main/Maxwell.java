import javax.swing.*;
import java.awt.*;

/**
 * Main class for the Maxwell's Demon simulation.
 * <p>
 * Sets up the main game window, adds the simulation panel and control buttons,
 * and starts the GUI application.
 */
public class Maxwell {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Maxwell's Demon");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(800, 600);

            PlayAreaPanel playArea = new PlayAreaPanel();

            JButton resetButton = new JButton("Reset");
            JButton addButton = new JButton("Add Particles");

            resetButton.addActionListener(e -> playArea.reset());
            addButton.addActionListener(e -> playArea.addParticles());

            JPanel buttonPanel = new JPanel();
            buttonPanel.add(resetButton);
            buttonPanel.add(addButton);

            JPanel mainPanel = new JPanel(new BorderLayout());
            mainPanel.add(playArea, BorderLayout.CENTER);
            mainPanel.add(buttonPanel, BorderLayout.SOUTH);

            frame.add(mainPanel);
            frame.setVisible(true);
        });
    }
}
