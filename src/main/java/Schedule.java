import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Schedule implements ActionListener {

    JFrame frame = new JFrame("Appointment Schedule");
    JPanel borderpane = new JPanel();
    JLabel btext = new JLabel();
    JLabel name = new JLabel();
    JLabel Department = new JLabel();
    JLabel VisitDate = new JLabel();
    JLabel VisitTime = new JLabel();
    JLabel Room_No = new JLabel();
    JTextField PName = new JTextField();
    JTextField Dept = new JTextField();
    JTextField VD = new JTextField();
    JTextField VT = new JTextField();
    JTextField RN = new JTextField();
    JButton Schedule = new JButton();
    JButton Reset = new JButton();

    Schedule(){


        borderpane.setBackground(new Color(24,90,170));
        borderpane.setBounds(0,0,2000,50);
        borderpane.setLayout(new BorderLayout());



        btext.setText("Appointment Schedule");
        btext.setHorizontalAlignment(JLabel.CENTER);
        btext.setVerticalAlignment(JLabel.CENTER);
        btext.setForeground(Color.WHITE);


        name.setText("Patient Name: ");
        name.setBounds(10,55,100,50);


        Department.setText("Department: ");
        Department.setBounds(10,100,100,50);


        VisitDate.setText("VisitDate: ");
        VisitDate.setBounds(10,150,100,50);


        VisitTime.setText("VisitTime: ");
        VisitTime.setBounds(10,200,100,50);


        Room_No.setText("Room_No: ");
        Room_No.setBounds(10,250,100,50);


//        PName.setPreferredSize(new Dimension(150,10));
        PName.setText("Patient_Name");
        PName.setBounds(120,65,150,30);
        PName.setFont(new Font("consolas",Font.PLAIN,15));


        Dept.setText("Department_Name");
        Dept.setBounds(120,110,150,30);


        VD.setText("Visit_Date");
        VD.setBounds(120,160,150,30);


        VT.setText("Visit_Time");
        VT.setBounds(120,210,150,30);


        RN.setText("Room_No");
        RN.setBounds(120,260,150,30);


        Schedule.setText("Schedule");
        Schedule.setBounds(10,350,150,30);
        Schedule.setFocusable(false);


        Reset.setText("Reset");
        Reset.setBounds(200,350,150,30);
        Reset.setFocusable(false);





        frame.setSize(500,500);
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setResizable(true);
        frame.setLayout(null);
        frame.setBackground(new Color(173,216,236));

        frame.add(borderpane);
        borderpane.add(btext);
        frame.add(name);
        frame.add(Department);
        frame.add(VisitDate);
        frame.add(VisitTime);
        frame.add(Room_No);
        frame.add(PName);
        frame.add(Dept);
        frame.add(VD);
        frame.add(VT);
        frame.add(RN);
        frame.add(Schedule);
        frame.add(Reset);

        frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == Schedule){

        }
        if(e.getSource() == Reset){

        }

    }


}
 