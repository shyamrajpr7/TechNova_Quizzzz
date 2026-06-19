import ui.HomeScreen;
import javax.swing.*;

/**
 * Main — Entry point for QuizMaster Pro.
 *
 * Run: javac -d out src/**\/*.java src/*.java
 *      java -cp out Main
 */
public class Main {
    public static void main(String[] args) {
        // Use system look and feel for better rendering on all platforms
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception e) {
            // Fall back to default
        }

        // Launch on Event Dispatch Thread (Swing thread safety)
        SwingUtilities.invokeLater(HomeScreen::new);
    }
}
