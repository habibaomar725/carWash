
package CarWashGUI;

import javax.swing.*;
import java.awt.*;
import carWash.UserManagement;

public class AdminDashboard extends JFrame {

    private UserManagement userManager;

    public AdminDashboard(UserManagement userManager) {

        this.userManager = userManager;

        setTitle("Admin Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        // Main panel
        JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(40, 50, 40, 50));

        // Dashboard title
        JLabel title = new JLabel(
                "Admin Dashboard",
                SwingConstants.CENTER);

        title.setFont(new Font("Arial", Font.BOLD, 30));

        mainPanel.add(title, BorderLayout.NORTH);

        // Buttons panel
        JPanel buttonsPanel = new JPanel(
                new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridx = 0;
        gbc.insets = new Insets(15, 10, 15, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Manage Employees button
        JButton manageButton = new JButton("Manage Employees");

        manageButton.setPreferredSize(
                new Dimension(280, 65));

        manageButton.setFont(
                new Font("Arial", Font.BOLD, 18));

        gbc.gridy = 0;
        buttonsPanel.add(manageButton, gbc);

        // Logout button
        JButton logoutButton = new JButton("Logout");

        logoutButton.setPreferredSize(
                new Dimension(280, 65));

        logoutButton.setFont(
                new Font("Arial", Font.BOLD, 18));

        gbc.gridy = 1;
        buttonsPanel.add(logoutButton, gbc);

        mainPanel.add(buttonsPanel, BorderLayout.CENTER);

        add(mainPanel);

        // Button actions
        manageButton.addActionListener(e -> {
            new EmployeeManagementFrame(userManager);
        });

        logoutButton.addActionListener(e -> {
            dispose();
        });

        setVisible(true);
    }
}
