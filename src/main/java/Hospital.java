
import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class Hospital extends JFrame {

    JTextField idField, nameField, deptField;
    JTextField expField, qualificationField;
    JTextField feeField, roomField;

    JButton addButton, updateButton, resetButton;

    Hospital() {

        setTitle("Doctor Entry Form");
        setSize(550, 500);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel title = new JLabel("Doctor Registration");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setBounds(150, 20, 300, 35);
        add(title);

        addLabel("Doctor ID", 50, 80);
        addLabel("Doctor Name", 50, 120);
        addLabel("Department", 50, 160);
        addLabel("Experience", 50, 200);
        addLabel("Qualification", 50, 240);
        addLabel("Consultation Fee", 50, 280);
        addLabel("Room Number", 50, 320);

        idField = addField(220, 80);
        nameField = addField(220, 120);
        deptField = addField(220, 160);
        expField = addField(220, 200);
        qualificationField = addField(220, 240);
        feeField = addField(220, 280);
        roomField = addField(220, 320);

        addButton = new JButton("Add");
        addButton.setBounds(50, 390, 110, 35);
        addButton.setBackground(Color.BLUE);
        addButton.setForeground(Color.WHITE);
        add(addButton);

        updateButton = new JButton("Update");
        updateButton.setBounds(190, 390, 110, 35);
        updateButton.setBackground(Color.GREEN);
        add(updateButton);

        resetButton = new JButton("Reset");
        resetButton.setBounds(330, 390, 110, 35);
        resetButton.setBackground(Color.RED);
        resetButton.setForeground(Color.WHITE);
        add(resetButton);

        addButton.addActionListener(e -> addDoctor());
        updateButton.addActionListener(e -> updateDoctor());
        resetButton.addActionListener(e -> resetFields());

        setVisible(true);
    }

    private void addLabel(String text, int x, int y) {
        JLabel label = new JLabel(text);
        label.setBounds(x, y, 150, 30);
        add(label);
    }

    private JTextField addField(int x, int y) {
        JTextField field = new JTextField();
        field.setBounds(x, y, 220, 30);
        add(field);
        return field;
    }

    // INSERT doctor into database
    private void addDoctor() {

        String sql = "INSERT INTO doctors " +
                "(doctor_name, department, experience_years, " +
                "qualification, consultation_fee, room_no) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nameField.getText().trim());
            ps.setString(2, deptField.getText().trim());
            ps.setInt(3, Integer.parseInt(expField.getText().trim()));
            ps.setString(4, qualificationField.getText().trim());
            ps.setDouble(5, Double.parseDouble(feeField.getText().trim()));
            ps.setString(6, roomField.getText().trim());

            if (nameField.getText().trim().isEmpty() ||
                    deptField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Name and department are required.");
                return;
            }

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this,
                    "Doctor Added Successfully!");

            resetFields();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Enter valid experience and consultation fee.");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                    "Database Error: " + e.getMessage());
        }
    }

    // UPDATE existing doctor
    private void updateDoctor() {

        String sql = "UPDATE doctors SET doctor_name=?, department=?, " +
                "experience_years=?, qualification=?, consultation_fee=?, " +
                "room_no=? WHERE doctor_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nameField.getText().trim());
            ps.setString(2, deptField.getText().trim());
            ps.setInt(3, Integer.parseInt(expField.getText().trim()));
            ps.setString(4, qualificationField.getText().trim());
            ps.setDouble(5, Double.parseDouble(feeField.getText().trim()));
            ps.setString(6, roomField.getText().trim());
            ps.setInt(7, Integer.parseInt(idField.getText().trim()));

            int result = ps.executeUpdate();

            if (result > 0) {
                JOptionPane.showMessageDialog(this,
                        "Doctor Updated Successfully!");
            } else {
                JOptionPane.showMessageDialog(this,
                        "Doctor ID not found!");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Enter valid ID, experience and fee.");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                    "Database Error: " + e.getMessage());
        }
    }

    private void resetFields() {
        idField.setText("");
        nameField.setText("");
        deptField.setText("");
        expField.setText("");
        qualificationField.setText("");
        feeField.setText("");
        roomField.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Hospital::new);
    }
}
