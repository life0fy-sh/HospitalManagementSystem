import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class LoginForm extends JFrame implements ActionListener
{
    JLabel l1, l2;
    JTextField username;
    JPasswordField pass;
    JButton login, clear;

    LoginForm()
    {
        setTitle("Login Form");
        setSize(500, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        l1 = new JLabel("Name");
        l1.setBounds(180, 50, 70, 35);
        add(l1);

        l2 = new JLabel("Password");
        l2.setBounds(180, 100, 70, 35);
        add(l2);

        username = new JTextField("admin");
        username.setBounds(250, 50, 200, 35);
        add(username);

        pass = new JPasswordField();
        pass.setBounds(250, 100, 200, 35);
        add(pass);

        login = new JButton("Login");
        login.setBounds(250, 150, 200, 35);
        login.setBackground(Color.BLUE);
        login.setForeground(Color.WHITE);
        login.addActionListener(this);
        add(login);

        clear = new JButton("Clear");
        clear.setBounds(250, 200, 200, 35);
        clear.addActionListener(this);
        add(clear);

        // Image
        ImageIcon hospital = new ImageIcon(
                "C:\\Users\\Admin\\Desktop\\hospital_m.jpg");

        Image img = hospital.getImage().getScaledInstance(
                150, 150, Image.SCALE_SMOOTH);

        ImageIcon scaledIcon = new ImageIcon(img);

        JLabel imageLabel = new JLabel(scaledIcon);
        imageLabel.setBounds(20, 80, 150, 150);
        add(imageLabel);

        getContentPane().setBackground(Color.WHITE);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e)
    {
        if (e.getSource() == login)
        {
            String pwd = new String(pass.getPassword());

            if (username.getText().equals("admin") &&
                    pwd.equals("1234"))
            {
                new HospitalDashboard();
                setVisible(false);
            }
            else
            {
                JOptionPane.showMessageDialog(
                        this,
                        "Not Logged In!"
                );
            }

            username.setText("");
            pass.setText("");
        }

        if (e.getSource() == clear)
        {
            username.setText("");
            pass.setText("");
        }
    }
}

public class Login
{
    public static void main(String[] args)
    {
        new LoginForm();
    }
}