package CarWashGUI;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import carWash.Employee;
import carWash.UserManagement;

public class EmployeeManagementFrame extends JFrame {
   

    private JTextField idField;
    private JTextField nameField;
    private JTextField usernameField;
    private JPasswordField passwordField;

    private JTable employeeTable;
    private DefaultTableModel tableModel;

    private UserManagement userManager;

    public EmployeeManagementFrame(UserManagement userManager) {

        this.userManager = userManager;

        setTitle("Employee Management");
        setSize(750, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 10, 10));

        idField = new JTextField();
        nameField = new JTextField();
        usernameField = new JTextField();
        passwordField = new JPasswordField();

        inputPanel.add(new JLabel("Employee ID:"));
        inputPanel.add(idField);

        inputPanel.add(new JLabel("Name:"));
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Username:"));
        inputPanel.add(usernameField);

        inputPanel.add(new JLabel("Password:"));
        inputPanel.add(passwordField);

        JPanel buttonPanel = new JPanel(new FlowLayout());

        JButton addButton = new JButton("Add");
        JButton updateButton = new JButton("Update");
        JButton deleteButton = new JButton("Delete");
        JButton searchButton = new JButton("Search");
        JButton showAllButton = new JButton("Show All");
        JButton clearButton = new JButton("Clear");

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(searchButton);
        buttonPanel.add(showAllButton);
        buttonPanel.add(clearButton);

        tableModel = new DefaultTableModel(
                new String[] { "ID", "Name", "Username" }, 0);

        employeeTable = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(employeeTable);

        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.add(inputPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        add(mainPanel);

        addButton.addActionListener(e -> addEmployee());

        updateButton.addActionListener(e -> updateEmployee());

        deleteButton.addActionListener(e -> deleteEmployee());

        searchButton.addActionListener(e -> searchEmployee());

        showAllButton.addActionListener(e -> refreshTable());

        clearButton.addActionListener(e -> clearFields());

        employeeTable.getSelectionModel()
                .addListSelectionListener(e -> {

                    if (!e.getValueIsAdjusting()) {

                        int selectedRow = employeeTable.getSelectedRow();

                        if (selectedRow != -1) {

                            idField.setText(
                                    tableModel.getValueAt(selectedRow, 0).toString());

                            nameField.setText(
                                    tableModel.getValueAt(selectedRow, 1).toString());

                            usernameField.setText(
                                    tableModel.getValueAt(selectedRow, 2).toString());
                        }
                    }
                });

        refreshTable();

        setVisible(true);
    }

    // Add employee
    private void addEmployee() {

        try {

            int id = Integer.parseInt(idField.getText());
            String name = nameField.getText();
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());

            if (name.isEmpty() || username.isEmpty()
                    || password.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this, "Please fill all fields.");
                return;
            }

            if (userManager.searchEmployee(id) != null) {

                JOptionPane.showMessageDialog(
                        this, "Employee ID already exists.");
                return;
            }

            Employee emp = new Employee(id, name, username, password);

            userManager.addEmployee(emp);

            JOptionPane.showMessageDialog(
                    this, "Employee added successfully!");

            refreshTable();
            clearFields();

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this, "Employee ID must be a number.");
        }
    }

    private void updateEmployee() {

        try {

            int id = Integer.parseInt(idField.getText());
            String newName = nameField.getText();

            if (newName.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this, "Enter the new employee name.");
                return;
            }

            boolean updated = userManager.updateEmployee(id, newName);

            if (updated) {

                JOptionPane.showMessageDialog(
                        this, "Employee updated successfully!");

                refreshTable();
                clearFields();

            } else {

                JOptionPane.showMessageDialog(
                        this, "Employee not found.");
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this, "Enter a valid Employee ID.");
        }
    }

    private void deleteEmployee() {

        try {

            int id = Integer.parseInt(idField.getText());

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to delete this employee?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {

                boolean deleted = userManager.deleteEmployee(id);

                if (deleted) {

                    JOptionPane.showMessageDialog(
                            this, "Employee deleted successfully!");

                    refreshTable();
                    clearFields();

                } else {

                    JOptionPane.showMessageDialog(
                            this, "Employee not found.");
                }
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this, "Enter a valid Employee ID.");
        }
    }

    private void searchEmployee() {

        try {

            int id = Integer.parseInt(idField.getText());

            Employee emp = userManager.searchEmployee(id);

            if (emp != null) {

                nameField.setText(emp.getName());
                usernameField.setText(emp.getUsername());

                tableModel.setRowCount(0);

                tableModel.addRow(new Object[] {
                        emp.getId(),
                        emp.getName(),
                        emp.getUsername()
                });

            } else {

                JOptionPane.showMessageDialog(
                        this, "Employee not found.");
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this, "Enter a valid Employee ID.");
        }
    }

    private void refreshTable() {

        tableModel.setRowCount(0);

        for (Employee emp : userManager.getEmployees()) {

            tableModel.addRow(new Object[] {
                    emp.getId(),
                    emp.getName(),
                    emp.getUsername()
            });
        }
    }

    private void clearFields() {

        idField.setText("");
        nameField.setText("");
        usernameField.setText("");
        passwordField.setText("");

        employeeTable.clearSelection();
    }

}
