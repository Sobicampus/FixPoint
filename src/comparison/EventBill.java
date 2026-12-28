package comparison;

import javax.swing.*;
import java.awt.*;

/** Event-driven style: code runs when the user clicks a button. */
public class EventBill {
    private static final int INSPECTION_FEE = 700;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(EventBill::createWindow);
    }

    private static void createWindow() {
        JCheckBox screen = new JCheckBox("Screen replacement - LKR 15000");
        JCheckBox battery = new JCheckBox("Battery replacement - LKR 6500");
        JCheckBox camera = new JCheckBox("Camera repair - LKR 9000");
        JButton button = new JButton("Calculate bill");
        JLabel result = new JLabel("Select services, then click the button.");

        // This runs only when the button is clicked
        button.addActionListener(event -> {
            int total = INSPECTION_FEE;
            if (screen.isSelected()) total += 15000;
            if (battery.isSelected()) total += 6500;
            if (camera.isSelected()) total += 9000;
            int discount = total > 25000 ? total / 10 : 0;

            result.setText("Total: " + total + "  Discount: " + discount
                    + "  To pay: " + (total - discount));
        });

        JFrame frame = new JFrame("FixPoint Bill");
        frame.setLayout(new GridLayout(5, 1));
        frame.add(screen);
        frame.add(battery);
        frame.add(camera);
        frame.add(button);
        frame.add(result);
        frame.setSize(420, 250);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}