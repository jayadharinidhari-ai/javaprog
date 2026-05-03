import javax.swing.*;

public class ka {
    public static void main(String[] args) {
        JFrame frame = new JFrame("My First GUI");
        JButton button = new JButton("Click Me");

        button.setBounds(100, 100, 100, 40);

        frame.add(button);
        frame.setSize(300, 300);
        frame.setLayout(null);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Important
        frame.setVisible(true);
    }
}