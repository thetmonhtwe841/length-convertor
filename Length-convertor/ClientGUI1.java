import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ClientGUI1 {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Client 1 - Celsius to Fahrenheit/Kelvin");
        frame.setSize(450, 250);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 20));

        JLabel label = new JLabel("Enter Celsius (°C): ");
        JTextField inputField = new JTextField(10);
        JButton btnF = new JButton("Convert to °F");
        JButton btnK = new JButton("Convert to K");
        JLabel resultLabel = new JLabel("Result: -");

        resultLabel.setFont(new Font("Arial", Font.BOLD, 14));

        frame.add(label);
        frame.add(inputField);
        frame.add(btnF);
        frame.add(btnK);
        frame.add(resultLabel);

        // Convert to Fahrenheit Button
        btnF.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    double input = Double.parseDouble(inputField.getText());
                    Registry registry = LocateRegistry.getRegistry("192.168.56.1", 1099); // မိမိစက် IP ထည့်ပါ
                    TempConverter converter = (TempConverter) registry.lookup("TempConverter");

                    double res = converter.celsiusToFahrenheit(input);
                    resultLabel.setText(String.format("Result: %.2f °F", res));
                } catch (Exception ex) {
                    resultLabel.setText("Error connecting to server!");
                }
            }
        });

        // Convert to Kelvin Button
        btnK.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    double input = Double.parseDouble(inputField.getText());
                    Registry registry = LocateRegistry.getRegistry("192.168.56.1", 1099); // မိမိစက် IP ထည့်ပါ
                    TempConverter converter = (TempConverter) registry.lookup("TempConverter");

                    double res = converter.celsiusToKelvin(input);
                    resultLabel.setText(String.format("Result: %.2f K", res));
                } catch (Exception ex) {
                    resultLabel.setText("Error connecting to server!");
                }
            }
        });

        frame.setVisible(true);
    }
}