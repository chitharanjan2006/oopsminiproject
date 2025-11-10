// MODULE 5: GUI Programming + FINAL PROJECT INTEGRATION

import javax.swing.*;
import java.awt.event.*;

public class Module5 extends JFrame {
    private JTextField nameField, distanceField, fuelField;
    private JButton calculateButton;

    public Module5() {
        setTitle("Fuel Consumption Calculator");
        setLayout(null);
        setSize(350, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel header = new JLabel("Fuel Consumption Calculator", SwingConstants.CENTER);
        header.setBounds(30, 10, 280, 25);
        add(header);

        JLabel nameLabel = new JLabel("Vehicle Name:");
        nameLabel.setBounds(30, 50, 100, 25);
        add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(150, 50, 150, 25);
        add(nameField);

        JLabel distLabel = new JLabel("Distance (km):");
        distLabel.setBounds(30, 90, 100, 25);
        add(distLabel);

        distanceField = new JTextField();
        distanceField.setBounds(150, 90, 150, 25);
        add(distanceField);

        JLabel fuelLabel = new JLabel("Fuel (L):");
        fuelLabel.setBounds(30, 130, 100, 25);
        add(fuelLabel);

        fuelField = new JTextField();
        fuelField.setBounds(150, 130, 150, 25);
        add(fuelField);

        calculateButton = new JButton("Calculate Efficiency");
        calculateButton.setBounds(80, 180, 180, 35);
        add(calculateButton);

        calculateButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    String name = nameField.getText();
                    double distance = Double.parseDouble(distanceField.getText());
                    double fuel = Double.parseDouble(fuelField.getText());

                    Module1 car = new Module1(name, distance, fuel);
                    Thread t = new Thread(new Module3<>(car));
                    t.start();

                    double eff = car.calculateEfficiency();
                    JOptionPane.showMessageDialog(null,
                            "Vehicle: " + name + "\nEfficiency: " + eff + " km/L",
                            "Result", JOptionPane.INFORMATION_MESSAGE);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Invalid input! Please enter valid numbers.");
                }
            }
        });
    }

    // === MAIN ENTRY POINT ===
    public static void main(String[] args) {
        System.out.println("=== Fuel Consumption Calculator Project ===");
        Module4.connect(); // Simulated DB
        new Module5().setVisible(true);
    }
}