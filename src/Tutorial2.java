import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class Tutorial2 {

    // Constructor
    public Tutorial2() {

        // Create the main window
        JFrame frame = new JFrame("Swing Tutorial 2");

        // Set window properties
        frame.setSize(400, 300);
        frame.setLayout(null);

        // Create a Label
        JLabel label = new JLabel("Welcome to Tutorial 2!");
        label.setBounds(120, 50, 150, 30);

        // Create a Button
        JButton button = new JButton("Click Me");
        button.setBounds(130, 100, 100, 40);

        // Add components
        frame.add(label);
        frame.add(button);

        // Close operation
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Display window
        frame.setVisible(true);
    }

    // Main method
    public static void main(String[] args) {
        new Tutorial2();
    }
}