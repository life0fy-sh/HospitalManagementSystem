import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Appoint extends JFrame implements ActionListener
{
    JLabel l1, l2, l3, l4, l5, l6, l7, l8;
    JTextField tf1;
    JButton btn1, btn2,btn3,btn4;
    Appoint()
    {
        setVisible(true);
        setSize(700, 700);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Patient Appointments");

        ImageIcon i1 = new ImageIcon("tick.jpg");
        l7 = new JLabel(i1);

        l1 = new JLabel("Patient Appointments");
        l1.setForeground(Color.blue);
        l1.setFont(new Font("Serif", Font.BOLD, 20));

        l2 = new JLabel("search-ID:");
        l3 = new JLabel("Department: Cardiology");
        l4 = new JLabel("Patient: Rahul kulkarni");
        l5 = new JLabel("Doctor : Meera Joshi");
        l6 = new JLabel("Status : Confirmed");
        tf1 = new JTextField();

        btn1 = new JButton("search");
        btn2 = new JButton("Confirm");
        btn3 = new JButton("Reschedule");
        btn4 = new JButton("cancel");

        btn1.setBackground(Color.BLUE);
        btn2.setBackground(Color.GREEN);
        btn3.setBackground(Color.ORANGE);
        btn4.setBackground(Color.RED);
        btn1.setForeground(Color.WHITE);
        btn2.setForeground(Color.WHITE);
        btn3.setForeground(Color.WHITE);
        btn4.setForeground(Color.WHITE);


        btn1.addActionListener(this);
        btn2.addActionListener(this);
        btn3.addActionListener(this);
        btn4.addActionListener(this);

        l1.setBounds(100, 30, 400, 30);
        l2.setBounds(80, 70, 200, 30);
        l3.setBounds(80, 110, 200, 30);
        l4.setBounds(80, 150, 200, 30);
        l5.setBounds(80, 190, 200, 30);
        l6.setBounds(80, 230, 200, 30);
        l7.setBounds(520, 170, 100, 100);
        tf1.setBounds(300, 70, 200, 30);
        btn1.setBounds(520, 70, 100, 30);
        btn2.setBounds(50, 350, 100, 30);
        btn3.setBounds(170, 350, 100, 30);
        btn4.setBounds(300, 350, 100, 30);

        add(l1);
        add(l2);
        add(l3);
        add(l4);
        add(l5);
        add(l6);
        add(tf1);
        add(btn1);
        add(btn2);
        add(btn4);
        add(btn3);
        add(l7);
    }

    public void actionPerformed(ActionEvent e)
    {
        if (e.getSource() == btn1)
        {
            JOptionPane.showMessageDialog(btn1, "Patient Searched");
        }
        if (e.getSource() == btn2)
        {
            JOptionPane.showMessageDialog(btn2, "Confirmed");

        }
        if (e.getSource() == btn3)
        {
            JOptionPane.showMessageDialog(btn3, "Appointment rescduled");
        }
        if (e.getSource() == btn4)
        {
            JOptionPane.showMessageDialog(btn4, "Appointment canceled");
        }

    }
    public static void main(String args[])
    {
        new Appoint();
    }
}