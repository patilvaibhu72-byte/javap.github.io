import javax.swing.*;
import javax.swing.border.BevelBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class EmployeeLeaveManagementSystem3 extends JFrame {

    private CardLayout cardLayout;
    private JPanel contentPanel;

    private String employeeId = "EMP001";
    private String employeeName = "Rahul Sharma";

    public EmployeeLeaveManagementSystem3() {

        setTitle("Employee Leave Management System");
        setSize(1200, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel sidebar = new JPanel();
        sidebar.setBackground(new Color(90, 130, 255));
        sidebar.setPreferredSize(new Dimension(220, 700));
        sidebar.setLayout(null);

        JLabel title = new JLabel("<html><center>LEAVE<br>MANAGEMENT<br>SYSTEM</center></html>");
        title.setBounds(20, 20, 180, 80);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 18));

        JButton dashboardBtn = new JButton("Dashboard");
        dashboardBtn.setBounds(30, 150, 150, 40);

        JButton applyBtn = new JButton("Apply Leave");
        applyBtn.setBounds(30, 220, 150, 40);

        JButton historyBtn = new JButton("My History");
        historyBtn.setBounds(30, 290, 150, 40);

        JButton logoutBtn = new JButton("Logout");
        logoutBtn.setBounds(30, 360, 150, 40);

        sidebar.add(title);
        sidebar.add(dashboardBtn);
        sidebar.add(applyBtn);
        sidebar.add(historyBtn);
        sidebar.add(logoutBtn);

        add(sidebar, BorderLayout.WEST);

        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);

        contentPanel.add(createDashboardPanel(), "dashboard");
        contentPanel.add(createApplyLeavePanel(), "apply");
        contentPanel.add(createHistoryPanel(), "history");

        add(contentPanel, BorderLayout.CENTER);

        dashboardBtn.addActionListener(e ->
                cardLayout.show(contentPanel, "dashboard"));

        applyBtn.addActionListener(e ->
                cardLayout.show(contentPanel, "apply"));

        historyBtn.addActionListener(e ->
                cardLayout.show(contentPanel, "history"));

        logoutBtn.addActionListener(e -> {
            int option = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to logout?",
                    "Logout",
                    JOptionPane.YES_NO_OPTION);

            if (option == JOptionPane.YES_OPTION) {
                dispose();
            }
        });
    }

    private JPanel createDashboardPanel() {

        JPanel panel = new JPanel(null);
        panel.setBackground(new Color(245, 245, 245));

        JPanel header = new JPanel(null);
        header.setBounds(20, 15, 920, 50);
        header.setBackground(Color.LIGHT_GRAY);
        header.setBorder(new BevelBorder(BevelBorder.RAISED));

        JLabel collegeLabel = new JLabel("LCMC Latur");
        collegeLabel.setBounds(15, 10, 250, 30);
        collegeLabel.setFont(new Font("Arial", Font.BOLD, 28));

        JLabel employeeLabel = new JLabel("Employee");
        employeeLabel.setBounds(720, 10, 150, 30);
        employeeLabel.setFont(new Font("Arial", Font.BOLD, 22));

        header.add(collegeLabel);
        header.add(employeeLabel);

        JLabel dashboardTitle = new JLabel("Employee Dashboard");
        dashboardTitle.setBounds(30, 100, 400, 40);
        dashboardTitle.setFont(new Font("Arial", Font.BOLD, 35));

        JButton applyLeave = new JButton("Apply Leave");
        applyLeave.setBounds(180, 220, 220, 70);

        JButton history = new JButton("My History");
        history.setBounds(500, 220, 220, 70);

        applyLeave.setFont(new Font("Arial", Font.BOLD, 18));
        history.setFont(new Font("Arial", Font.BOLD, 18));

        applyLeave.addActionListener(e ->
                cardLayout.show(contentPanel, "apply"));

        history.addActionListener(e ->
                cardLayout.show(contentPanel, "history"));

        JLabel footer = new JLabel("© Employee Leave Management System", SwingConstants.CENTER);
        footer.setBounds(20, 600, 920, 25);
        footer.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        footer.setForeground(Color.RED);

        panel.add(header);
        panel.add(dashboardTitle);
        panel.add(applyLeave);
        panel.add(history);
        panel.add(footer);

        return panel;
    }

    private JPanel createApplyLeavePanel() {

        JPanel panel = new JPanel(null);
        panel.setBackground(new Color(245, 245, 245));

        JLabel title = new JLabel("Apply For Leave");
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setBounds(30, 30, 300, 40);

        JTextField empId = new JTextField(employeeId);
        empId.setEditable(false);
        empId.setBounds(30, 120, 180, 30);

        JTextField empName = new JTextField(employeeName);
        empName.setEditable(false);
        empName.setBounds(250, 120, 180, 30);

        JComboBox<String> leaveType = new JComboBox<>(
                new String[]{"Casual Leave", "Sick Leave", "Earned Leave"});
        leaveType.setBounds(30, 200, 180, 30);

        JTextField fromDate = new JTextField();
        fromDate.setBounds(250, 200, 120, 30);

        JTextField toDate = new JTextField();
        toDate.setBounds(400, 200, 120, 30);

        JTextField duration = new JTextField();
        duration.setBounds(30, 280, 180, 30);

        JTextArea reason = new JTextArea();
        JScrollPane scroll = new JScrollPane(reason);
        scroll.setBounds(30, 360, 400, 80);

        JButton submit = new JButton("Submit Request");
        submit.setBounds(30, 480, 160, 40);

        JButton reset = new JButton("Reset");
        reset.setBounds(220, 480, 120, 40);

        submit.addActionListener(e ->
                JOptionPane.showMessageDialog(this,
                        "Leave Request Submitted Successfully!"));

        reset.addActionListener(e -> {
            fromDate.setText("");
            toDate.setText("");
            duration.setText("");
            reason.setText("");
        });

        panel.add(title);

        panel.add(new JLabel("Employee ID")).setBounds(30, 95, 100, 20);
        panel.add(empId);

        panel.add(new JLabel("Employee Name")).setBounds(250, 95, 120, 20);
        panel.add(empName);

        panel.add(new JLabel("Leave Type")).setBounds(30, 175, 100, 20);
        panel.add(leaveType);

        panel.add(new JLabel("From Date")).setBounds(250, 175, 100, 20);
        panel.add(fromDate);

        panel.add(new JLabel("To Date")).setBounds(400, 175, 100, 20);
        panel.add(toDate);

        panel.add(new JLabel("Duration")).setBounds(30, 255, 100, 20);
        panel.add(duration);

        panel.add(new JLabel("Reason")).setBounds(30, 335, 100, 20);
        panel.add(scroll);

        panel.add(submit);
        panel.add(reset);

        return panel;
    }

    private JPanel createHistoryPanel() {

        JPanel panel = new JPanel(null);
        panel.setBackground(new Color(245, 245, 245));

        JLabel title = new JLabel("My Leave History");
        title.setFont(new Font("Arial", Font.BOLD, 30));
        title.setBounds(30, 30, 350, 40);

        String[][] data = {
                {"Casual Leave", "01/06/2026", "02/06/2026", "Approved"},
                {"Sick Leave", "10/06/2026", "11/06/2026", "Pending"},
                {"Earned Leave", "15/05/2026", "18/05/2026", "Approved"}
        };

        JTable table = new JTable(new DefaultTableModel(
                data,
                new String[]{"Leave Type", "From Date", "To Date", "Status"}
        ));

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(30, 100, 850, 300);

        panel.add(title);
        panel.add(scrollPane);

        return panel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
                new EmployeeLeaveManagementSystem3().setVisible(true));
    }
}