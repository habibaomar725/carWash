
package CarWashGUI;

import javax.swing.*;
import java.awt.*;

import carWash.User;
import carWash.UserManagement;
import carWash.Admin;
import carWash.LoginManager;

public class LoginFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;

    private LoginManager loginManager;
    private UserManagement userManager;
  
    public LoginFrame(LoginManager loginManager,
            UserManagement userManager) {

        this.loginManager = loginManager;
        this.userManager = userManager;

        setTitle("Car Wash Management - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        // Main panel
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(40, 40, 40, 40));

        // Title
        JLabel title = new JLabel(
                "Car Wash Management System",
                SwingConstants.CENTER);

        title.setFont(new Font("Arial", Font.BOLD, 28));

        mainPanel.add(title, BorderLayout.NORTH);

        // Form panel
        JPanel formPanel = new JPanel(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel usernameLabel = new JLabel("Username:");
        JLabel passwordLabel = new JLabel("Password:");

        usernameField = new JTextField(20);
        passwordField = new JPasswordField(20);

        usernameLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        passwordLabel.setFont(new Font("Arial", Font.PLAIN, 18));

        usernameField.setPreferredSize(new Dimension(280, 40));
        passwordField.setPreferredSize(new Dimension(280, 40));

        // Username row
        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(usernameLabel, gbc);

        gbc.gridx = 1;
        formPanel.add(usernameField, gbc);

        // Password row
        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(passwordLabel, gbc);

        gbc.gridx = 1;
        formPanel.add(passwordField, gbc);

        // Center the form
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.add(formPanel);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // Login button
        JButton loginButton = new JButton("Login");

        loginButton.setPreferredSize(new Dimension(160, 45));
        loginButton.setFont(new Font("Arial", Font.BOLD, 18));

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(loginButton);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        loginButton.addActionListener(e -> login());

        setVisible(true);
    }    
    
    private void login() {

        String username = usernameField.getText();

        String password = new String(passwordField.getPassword());

        User user = loginManager.login(username, password);

        if (user == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid username or password");

            return;
        }

        JOptionPane.showMessageDialog(
                this,
                "Welcome " + user.getName());

        dispose();

        if (user instanceof Admin) {

            new AdminDashboard(userManager);

        } else {

            JOptionPane.showMessageDialog(
                    null,
                    "Employee dashboard will be opened here.");
        }
    }
}
