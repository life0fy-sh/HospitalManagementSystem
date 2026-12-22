import javax.swing.*;
import java.awt.*;

public class HospitalDashboard extends JFrame {
    public HospitalDashboard() {
        setTitle("Hospital Dashboard");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Header Panel
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(24, 90, 170));
        headerPanel.setPreferredSize(new Dimension(0, 60));
        JLabel headertitle = new JLabel("HOSPITAL MANAGEMENT DASHBOARD");
        headertitle.setForeground(Color.WHITE);
        headertitle.setFont(new Font("Times New Roman",Font.BOLD,40));
        headerPanel.add(headertitle, BorderLayout.WEST);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));
        add(headerPanel, BorderLayout.NORTH);

        // LEFT Sidebar
        JPanel sidebarPanel = new JPanel();
        sidebarPanel.setBackground(new Color(33, 47, 61));
        sidebarPanel.setPreferredSize(new Dimension(200, 0));
        sidebarPanel.setLayout(new GridLayout(8, 1, 0, 12));
        sidebarPanel.setBorder(BorderFactory.createEmptyBorder(20, 15, 20, 15));

        String[] menuItems = {
                " Dashboard", " Doctors", " Patient Reg.","Appointments",
                " OPD Schedule", " Billing", " Logout"
        };

        for (String item : menuItems) {
            JButton btn = new JButton(item);
            btn.setBackground(new Color(52, 73, 94));
            btn.setForeground(Color.WHITE);
            btn.setFocusPainted(false); // Removes the thin focus border around text when clicked

            btn.addActionListener(e -> handleMenuClick(item));
            sidebarPanel.add(btn);
        }
        add(sidebarPanel, BorderLayout.WEST);
        // Center Workspace
        JPanel centerPanel = new JPanel(new BorderLayout(0, 20));
        centerPanel.setBackground(new Color(173, 216, 230));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        JLabel titleLabel = new JLabel("Quality Patient Care");
        titleLabel.setForeground(Color.BLACK);
        titleLabel.setFont(new Font("Times New Roman", Font.BOLD, 44));
        centerPanel.add(titleLabel, BorderLayout.NORTH);

        // Panel to hold the 4 cards below the title
        JPanel cardsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        cardsPanel.setOpaque(false);
        cardsPanel.add(createSectionCard("Active Patients", "142", new Color(41, 128, 185)));
        cardsPanel.add(createSectionCard("Admitted Patients", "38", new Color(39, 174, 96)));
        cardsPanel.add(createSectionCard("Appointments", "64", new Color(230, 126, 34)));
        cardsPanel.add(createSectionCard("Available Beds", "19", new Color(142, 68, 173)));

        centerPanel.add(cardsPanel, BorderLayout.CENTER);
        add(centerPanel, BorderLayout.CENTER);

    }

    private void handleMenuClick(String menuItem) {
        switch (menuItem.trim()) {
            case "Dashboard":
                JOptionPane.showMessageDialog(this, "Dashboard clicked");
                break;
            case "Doctors":
                new Hospital();
                setVisible(false);
                break;
            case "Patient Reg.":
                new Patient();
                setVisible(false);
                break;
            case  "Appointments" :
                new Appoint();
                setVisible(false);
                break;
            case "OPD Schedule":
                new Schedule();
                setVisible(false);
                break;
            case "Billing":
                JFrame billings = new JFrame("Billing Page");
                billings.setSize(700, 450);
                billings.setLocationRelativeTo(null);
                billings.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                billings.setVisible(true);
                break;
            case "🚪 Logout":
                for (Window w : Window.getWindows()) {
                    w.dispose();
                }
                break;
            default:
                break;
        }
    }

    // Added the missing method required to compile
    private JPanel createSectionCard(String title, String value, Color bgColor) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(bgColor);
        card.setPreferredSize(new Dimension(160, 100));
        card.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel titleLbl = new JLabel(title);
        titleLbl.setForeground(Color.WHITE);
        titleLbl.setFont(new Font("SansSerif", Font.BOLD, 14));

        JLabel valueLbl = new JLabel(value);
        valueLbl.setForeground(Color.WHITE);
        valueLbl.setFont(new Font("SansSerif", Font.BOLD, 28));

        card.add(titleLbl, BorderLayout.NORTH);
        card.add(valueLbl, BorderLayout.CENTER);

        return card;
    }

    public static void main(String[] args) {
        HospitalDashboard frame = new HospitalDashboard();
        frame.setVisible(true);
    }
}