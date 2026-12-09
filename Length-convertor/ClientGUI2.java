import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ClientGUI2 {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Client 2 - Fahrenheit & Kelvin Converter");
        frame.setSize(450, 250);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 20));

        JLabel label = new JLabel("Enter Value: ");
        JTextField inputField = new JTextField(10);
        JButton btnFtoC = new JButton("°F to °C");
        JButton btnKtoC = new JButton("K to °C");
        JButton btnFtoK = new JButton("°F to K");
        JLabel resultLabel = new JLabel("Result: -");

        resultLabel.setFont(new Font("Arial", Font.BOLD, 14));

        frame.add(label);
        frame.add(inputField);
        frame.add(btnFtoC);
        frame.add(btnKtoC);
        frame.add(btnFtoK);
        frame.add(resultLabel);

        // Fahrenheit to Celsius
        btnFtoC.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    double input = Double.parseDouble(inputField.getText());
                    Registry registry = LocateRegistry.getRegistry("192.168.56.1", 1099); // မိမိစက် IP ထည့်ပါ
                    TempConverter converter = (TempConverter) registry.lookup("TempConverter");

                    double res = converter.fahrenheitToCelsius(input);
                    resultLabel.setText(String.format("Result: %.2f °C", res));
                } catch (Exception ex) {
                    resultLabel.setText("Error connecting to server!");
                }
            }
        });

        // Kelvin to Celsius
        btnKtoC.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    double input = Double.parseDouble(inputField.getText());
                    Registry registry = LocateRegistry.getRegistry("192.168.56.1", 1099); // မိမိစက် IP ထည့်ပါ
                    TempConverter converter = (TempConverter) registry.lookup("TempConverter");

                    double res = converter.kelvinToCelsius(input);
                    resultLabel.setText(String.format("Result: %.2f °C", res));
                } catch (Exception ex) {
                    resultLabel.setText("Error connecting to server!");
                }
            }
        });

        // Fahrenheit to Kelvin
        btnFtoK.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    double input = Double.parseDouble(inputField.getText());
                    Registry registry = LocateRegistry.getRegistry("192.168.56.1", 1099); // မိမိစက် IP ထည့်ပါ
                    TempConverter converter = (TempConverter) registry.lookup("TempConverter");

                    double res = converter.fahrenheitToKelvin(input);
                    resultLabel.setText(String.format("Result: %.2f K", res));
                } catch (Exception ex) {
                    resultLabel.setText("Error connecting to server!");
                }
            }
        });

        frame.setVisible(true);
    }
}