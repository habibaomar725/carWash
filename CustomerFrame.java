/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.carwash;

/**
 *
 * @author zbook
 */
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class CustomerFrame extends JFrame {

    private CustomerManager manager;

    private JTextField idField, nameField, phoneField, addressField, searchField;
    private DefaultTableModel tableModel;
    private JTable table;

    public CustomerFrame(CustomerManager manager) {
        this.manager = manager;

        setTitle("Car Wash - Customer Management");
        setSize(850, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // ---------- العنوان ----------
        JLabel title = new JLabel("Car Wash - Customer Management", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setBorder(BorderFactory.createEmptyBorder(15, 0, 5, 0));
        add(title, BorderLayout.NORTH);

        // ---------- الفورم ----------
        idField = new JTextField();
        idField.setEditable(false); // بيتولد لوحده
        nameField = new JTextField();
        phoneField = new JTextField();
        addressField = new JTextField();

        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Customer Information"));
        formPanel.add(new JLabel("Customer ID:"));
        formPanel.add(idField);
        formPanel.add(new JLabel("Name:"));
        formPanel.add(nameField);
        formPanel.add(new JLabel("Phone (11 digits):"));
        formPanel.add(phoneField);
        formPanel.add(new JLabel("Address:"));
        formPanel.add(addressField);

        // ---------- الأزرار ----------
        JButton addBtn = new JButton("Add Customer");
        JButton updateBtn = new JButton("Update Customer");
        JButton clearBtn = new JButton("Clear");

        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        buttonsPanel.add(addBtn);
        buttonsPanel.add(updateBtn);
        buttonsPanel.add(clearBtn);

        JPanel topPanel = new JPanel(new BorderLayout(5, 5));
        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(buttonsPanel, BorderLayout.SOUTH);

        // ---------- البحث ----------
        searchField = new JTextField(15);
        JButton searchBtn = new JButton("Search");
        JButton showAllBtn = new JButton("Show All");

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.add(new JLabel("Search by ID or Name:"));
        searchPanel.add(searchField);
        searchPanel.add(searchBtn);
        searchPanel.add(showAllBtn);

        // ---------- الجدول ----------
        String[] columns = {"Customer ID", "Name", "Phone", "Address"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JPanel tablePanel = new JPanel(new BorderLayout(5, 5));
        tablePanel.setBorder(BorderFactory.createTitledBorder("All Customers"));
        tablePanel.add(searchPanel, BorderLayout.NORTH);
        tablePanel.add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(0, 15, 15, 15));
        centerPanel.add(topPanel, BorderLayout.NORTH);
        centerPanel.add(tablePanel, BorderLayout.CENTER);
        add(centerPanel, BorderLayout.CENTER);

        // ---------- ربط الأزرار بالكود ----------
        addBtn.addActionListener(e -> addCustomer());
        updateBtn.addActionListener(e -> updateCustomer());
        clearBtn.addActionListener(e -> clearFields());
        searchBtn.addActionListener(e -> searchCustomer());
        showAllBtn.addActionListener(e -> {
            searchField.setText("");
            refreshTable(manager.getAllCustomers());
        });

        // لما تدوسي على صف، بياناته تظهر في الحقول
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
                int row = table.getSelectedRow();
                idField.setText(tableModel.getValueAt(row, 0).toString());
                nameField.setText(tableModel.getValueAt(row, 1).toString());
                phoneField.setText(tableModel.getValueAt(row, 2).toString());
                addressField.setText(tableModel.getValueAt(row, 3).toString());
            }
        });

        clearFields();
        refreshTable(manager.getAllCustomers());
    }

    // ---------- الدوال ----------

    private void addCustomer() {
        String name = nameField.getText().trim();
        String phone = phoneField.getText().trim();
        String address = addressField.getText().trim();

        if (address.isEmpty()) {
            showError("Address cannot be empty");
            return;
        }

        try {
            // الـ Customer بيرمي Exception لو الاسم فاضي أو التليفون غلط
            Customer c = new Customer(manager.getNextId(), name, phone, address);
            if (manager.addCustomer(c)) {
                JOptionPane.showMessageDialog(this, "Customer added successfully");
                clearFields();
                refreshTable(manager.getAllCustomers());
            } else {
                showError("A customer with this ID already exists");
            }
        } catch (IllegalArgumentException ex) {
            showError(ex.getMessage());
        }
    }

    private void updateCustomer() {
        if (table.getSelectedRow() == -1) {
            showError("Select a customer from the table first");
            return;
        }

        String name = nameField.getText().trim();
        String phone = phoneField.getText().trim();
        String address = addressField.getText().trim();

        if (address.isEmpty()) {
            showError("Address cannot be empty");
            return;
        }

        try {
            int id = Integer.parseInt(idField.getText());
            if (manager.updateCustomer(id, name, phone, address)) {
                JOptionPane.showMessageDialog(this, "Customer updated successfully");
                clearFields();
                refreshTable(manager.getAllCustomers());
            } else {
                showError("Customer not found");
            }
        } catch (IllegalArgumentException ex) {
            showError(ex.getMessage());
        }
    }

    private void searchCustomer() {
        String text = searchField.getText().trim();
        if (text.isEmpty()) {
            refreshTable(manager.getAllCustomers());
            return;
        }

        ArrayList<Customer> result = new ArrayList<>();
        try {
            // لو اللي اتكتب رقم، نبحث بالـ id
            int id = Integer.parseInt(text);
            Customer c = manager.searchById(id);
            if (c != null) result.add(c);
        } catch (NumberFormatException ex) {
            // لو مش رقم، نبحث بالاسم
            result = manager.searchByName(text);
        }

        if (result.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No customers found");
        }
        refreshTable(result);
    }

    private void refreshTable(ArrayList<Customer> list) {
        tableModel.setRowCount(0);
        for (Customer c : list) {
            tableModel.addRow(new Object[]{
                c.getId(), c.getName(), c.getPhone(), c.getAddress()
            });
        }
    }

    private void clearFields() {
        idField.setText(String.valueOf(manager.getNextId()));
        nameField.setText("");
        phoneField.setText("");
        addressField.setText("");
        table.clearSelection();
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    // ---------- للتجربة بس ----------
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CustomerManager cm = new CustomerManager();
            new CustomerFrame(cm).setVisible(true);
        });
    }
}