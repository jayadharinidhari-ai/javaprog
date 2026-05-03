import javax.swing.*;
import java.awt.event.*;

public class two {
    public static void main(String[] args) {

        // Create Frame
        JFrame frame = new JFrame("Button Event Example");

        // Create Button
        JButton button = new JButton("Click Me");
        button.setBounds(100, 100, 120, 40);

        // Add Action Listener (button click event)
        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.out.println("Button clicked!");
                JOptionPane.showMessageDialog(frame, "Button was clicked!");
            }
        });

        // Add button to frame
        frame.add(button);

        // Frame settings
        frame.setSize(300, 300);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}