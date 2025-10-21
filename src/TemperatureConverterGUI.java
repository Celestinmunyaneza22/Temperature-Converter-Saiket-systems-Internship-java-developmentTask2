import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TemperatureConverterGUI extends JFrame {
    private JComboBox<String> inputScale;
    private JComboBox<String> outputScale;
    private JTextField inputField;
    private JLabel resultLabel;

    public TemperatureConverterGUI() {
        setTitle("Temperature Converter");
        setSize(400, 250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center the window

        // Create UI components
        JLabel inputLabel = new JLabel("Enter Temperature:");
        inputField = new JTextField(10);

        String[] scales = {"Celsius", "Fahrenheit"};
        inputScale = new JComboBox<>(scales);
        outputScale = new JComboBox<>(scales);

        JButton convertButton = new JButton("Convert");
        resultLabel = new JLabel("Result will be shown here");

        // Set layout
        setLayout(new GridLayout(6, 1, 10, 5));
        add(inputLabel);
        add(inputField);
        add(new JLabel("From:"));
        add(inputScale);
        add(new JLabel("To:"));
        add(outputScale);
        add(convertButton);
        add(resultLabel);

        // Add button click event
        convertButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                convertTemperature();
            }
        });
    }

    private void convertTemperature() {
        try {
            double inputTemp = Double.parseDouble(inputField.getText());
            String fromScale = (String) inputScale.getSelectedItem();
            String toScale = (String) outputScale.getSelectedItem();

            double result;

            if (fromScale.equals(toScale)) {
                result = inputTemp;
            } else if (fromScale.equals("Celsius") && toScale.equals("Fahrenheit")) {
                result = (inputTemp * 9 / 5) + 32;
            } else {
                result = (inputTemp - 32) * 5 / 9;
            }

            resultLabel.setText(String.format("Converted: %.2f %s", result, toScale));
        } catch (NumberFormatException e) {
            resultLabel.setText("Please enter a valid number.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TemperatureConverterGUI converter = new TemperatureConverterGUI();
            converter.setVisible(true);
        });
    }

}
