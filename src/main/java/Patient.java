import javax.swing.*;
import java.awt.*;

public class Patient {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Patient Registration");
        frame.setSize(500, 700);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        // Label
        JLabel title = new JLabel("Patient Registration");
        title.setFont(new Font("Arial", Font.BOLD, 25));
        title.setBounds(100, 30, 300, 40);
        frame.add(title);

        // For name
        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(50, 100, 100, 30);
        frame.add(nameLabel);

        JTextField nameField = new JTextField();
        nameField.setBounds(180, 100, 200, 30);
        frame.add(nameField);

        // For email
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(50, 150, 100, 30);
        frame.add(emailLabel);

        JTextField emailField = new JTextField();
        emailField.setBounds(180, 150, 200, 30);
        frame.add(emailField);

        // For phone
        JLabel phoneLabel = new JLabel("Phone Number:");
        phoneLabel.setBounds(50, 200, 120, 30);
        frame.add(phoneLabel);

        JTextField phoneField = new JTextField();
        phoneField.setBounds(180, 200, 200, 30);
        frame.add(phoneField);

        // For blood group
        JLabel bloodLabel = new JLabel("Blood Group:");
        bloodLabel.setBounds(50, 250, 100, 30);
        frame.add(bloodLabel);

        String[] group = {
                "B+",
                "AB-",
                "AB+",
                "O"
        };

        JComboBox<String> groupBox = new JComboBox<>(group);
        groupBox.setBounds(180, 250, 200, 30);
        frame.add(groupBox);

        // For ward type
        JLabel wardLabel = new JLabel("Ward Type:");
        wardLabel.setBounds(50, 300, 100, 30);
        frame.add(wardLabel);

        JTextField wardField = new JTextField();
        wardField.setBounds(180, 300, 200, 30);
        frame.add(wardField);

        // For register and reset
        JButton regiButton = new JButton("Register");
        regiButton.setBackground(Color.RED);
        regiButton.setBounds(100, 370, 120, 35);
        frame.add(regiButton);

        JButton resetButton = new JButton("Reset");
        resetButton.setBackground(Color.BLUE);
        resetButton.setBounds(250, 370, 120, 35);
        frame.add(resetButton);

        // Register Button Action
        regiButton.addActionListener(e -> {
            String message =
                    "Name: " + nameField.getText() +
                            "\nEmail: " + emailField.getText() +
                            "\nPhone: " + phoneField.getText() +
                            "\nBlood Group: " + groupBox.getSelectedItem() +
                            "\nWard Type: " + wardField.getText();

            JOptionPane.showMessageDialog(frame, message,
                    "Registration Details",
                    JOptionPane.INFORMATION_MESSAGE);
        });

        // Reset Button Action
        resetButton.addActionListener(e -> {
            nameField.setText("");
            emailField.setText("");
            phoneField.setText("");
            wardField.setText("");
            groupBox.setSelectedIndex(0);
        });

        frame.setVisible(true);
    }
}
