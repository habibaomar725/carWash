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
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;

public class VehicleFrame extends JFrame {

    private CustomerManager customerManager;
    private VehicleManager vehicleManager;

    private JTextField plateField, modelField, colorField, searchField;
    private JComboBox<String> ownerCombo;
    private DefaultTableModel tableModel;
    private JTable table;

    public VehicleFrame(CustomerManager customerManager, VehicleManager vehicleManager) {
        this.customerManager = customerManager;
        this.vehicleManager = vehicleManager;

        setTitle("Car Wash - Vehicle Management");
        setSize(850, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // ---------- العنوان ----------
        JLabel title = new JLabel("Car Wash - Vehicle Management", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setBorder(BorderFactory.createEmptyBorder(15, 0, 5, 0));
        add(title, BorderLayout.NORTH);

        // ---------- الفورم ----------
        plateField = new JTextField();
        modelField = new JTextField();
        colorField = new JTextField();
        ownerCombo = new JComboBox<>();

        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Vehicle Information"));
        formPanel.add(new JLabel("License Plate:"));
        formPanel.add(plateField);
        formPanel.add(new JLabel("Model:"));
        formPanel.add(modelField);
        formPanel.add(new JLabel("Color:"));
        formPanel.add(colorField);
        formPanel.add(new JLabel("Owner (Customer):"));
        formPanel.add(ownerCombo);

        // ---------- الأزرار ----------
        JButton addBtn = new JButton("Add Vehicle");
        JButton updateBtn = new JButton("Update Vehicle");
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
        searchPanel.add(new JLabel("Search by Plate or Owner ID:"));
        searchPanel.add(searchField);
        searchPanel.add(searchBtn);
        searchPanel.add(showAllBtn);

        // ---------- الجدول ----------
        String[] columns = {"License Plate", "Model", "Color", "Owner ID", "Owner Name"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JPanel tablePanel = new JPanel(new BorderLayout(5, 5));
        tablePanel.setBorder(BorderFactory.createTitledBorder("All Vehicles"));
        tablePanel.add(searchPanel, BorderLayout.NORTH);
        tablePanel.add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(0, 15, 15, 15));
        centerPanel.add(topPanel, BorderLayout.NORTH);
        centerPanel.add(tablePanel, BorderLayout.CENTER);
        add(centerPanel, BorderLayout.CENTER);

        // ---------- ربط الأزرار بالكود ----------
        addBtn.addActionListener(e -> addVehicle());
        updateBtn.addActionListener(e -> updateVehicle());
        clearBtn.addActionListener(e -> clearFields());
        searchBtn.addActionListener(e -> searchVehicle());
        showAllBtn.addActionListener(e -> {
            searchField.setText("");
            refreshTable(vehicleManager.getAllVehicles());
        });

        // لما تدوسي على صف، بياناته تظهر في الحقول
        // رقم اللوحة والمالك مبيتعدلوش، بس الموديل واللون
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
                int row = table.getSelectedRow();
                plateField.setText(tableModel.getValueAt(row, 0).toString());
                modelField.setText(tableModel.getValueAt(row, 1).toString());
                colorField.setText(tableModel.getValueAt(row, 2).toString());
                selectOwner((int) tableModel.getValueAt(row, 3));
                plateField.setEditable(false);
                ownerCombo.setEnabled(false);
            }
        });

        // كل ما الشاشة تتفتح، نحدّث قائمة العملاء (عشان لو اتضاف عميل جديد)
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowActivated(WindowEvent e) {
                if (ownerCombo.isEnabled()) {
                    refreshOwners();
                }
            }
        });

        refreshOwners();
        refreshTable(vehicleManager.getAllVehicles());
    }

    // ---------- الدوال ----------

    private void addVehicle() {
        String plate = plateField.getText().trim();
        String model = modelField.getText().trim();
        String color = colorField.getText().trim();

        if (ownerCombo.getSelectedItem() == null) {
            showError("Register a customer first");
            return;
        }
        if (model.isEmpty() || color.isEmpty()) {
            showError("Model and color cannot be empty");
            return;
        }

        try {
            int ownerId = getSelectedOwnerId();
            Vehicle v = new Vehicle(plate, model, color, ownerId);
            int result = vehicleManager.addVehicle(v);

            if (result == 0) {
                JOptionPane.showMessageDialog(this, "Vehicle added successfully");
                clearFields();
                refreshTable(vehicleManager.getAllVehicles());
            } else if (result == 1) {
                showError("A vehicle with this plate number already exists");
            } else {
                showError("Owner not found");
            }
        } catch (IllegalArgumentException ex) {
            showError(ex.getMessage()); // رقم اللوحة فاضي
        }
    }

    private void updateVehicle() {
        if (table.getSelectedRow() == -1) {
            showError("Select a vehicle from the table first");
            return;
        }

        String model = modelField.getText().trim();
        String color = colorField.getText().trim();
        if (model.isEmpty() || color.isEmpty()) {
            showError("Model and color cannot be empty");
            return;
        }

        Vehicle v = vehicleManager.searchByPlate(plateField.getText().trim());
        if (v == null) {
            showError("Vehicle not found");
            return;
        }

        v.setModel(model);
        v.setColor(color);
        vehicleManager.saveToFile();

        JOptionPane.showMessageDialog(this, "Vehicle updated successfully");
        clearFields();
        refreshTable(vehicleManager.getAllVehicles());
    }

    private void searchVehicle() {
        String text = searchField.getText().trim();
        if (text.isEmpty()) {
            refreshTable(vehicleManager.getAllVehicles());
            return;
        }

        ArrayList<Vehicle> result = new ArrayList<>();

        // الأول نبحث برقم اللوحة
        Vehicle v = vehicleManager.searchByPlate(text);
        if (v != null) {
            result.add(v);
        } else {
            // لو مش لوحة، ونص البحث رقم، نبحث بالـ id بتاع المالك
            try {
                int ownerId = Integer.parseInt(text);
                result = vehicleManager.getVehiclesByOwner(ownerId);
            } catch (NumberFormatException ex) {
                // مش رقم ومش لوحة، النتيجة فاضية
            }
        }

        if (result.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No vehicles found");
        }
        refreshTable(result);
    }

    private void refreshTable(ArrayList<Vehicle> list) {
        tableModel.setRowCount(0);
        for (Vehicle v : list) {
            Customer owner = customerManager.searchById(v.getOwnerId());
            String ownerName = (owner != null) ? owner.getName() : "Unknown";
            tableModel.addRow(new Object[]{
                v.getPlateNumber(), v.getModel(), v.getColor(), v.getOwnerId(), ownerName
            });
        }
    }

    // بيملّي القائمة المنسدلة بالعملاء: "1 - Ahmed"
    private void refreshOwners() {
        ownerCombo.removeAllItems();
        for (Customer c : customerManager.getAllCustomers()) {
            ownerCombo.addItem(c.getId() + " - " + c.getName());
        }
    }

    // بيجيب الـ id من النص "1 - Ahmed"
    private int getSelectedOwnerId() {
        String item = (String) ownerCombo.getSelectedItem();
        return Integer.parseInt(item.split(" - ")[0]);
    }

    private void selectOwner(int ownerId) {
        for (int i = 0; i < ownerCombo.getItemCount(); i++) {
            if (ownerCombo.getItemAt(i).startsWith(ownerId + " - ")) {
                ownerCombo.setSelectedIndex(i);
                return;
            }
        }
    }

    private void clearFields() {
        plateField.setText("");
        modelField.setText("");
        colorField.setText("");
        plateField.setEditable(true);
        ownerCombo.setEnabled(true);
        table.clearSelection();
        refreshOwners();
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    // ---------- للتجربة بس ----------
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CustomerManager cm = new CustomerManager();
            VehicleManager vm = new VehicleManager(cm);
            new VehicleFrame(cm, vm).setVisible(true);
        });
    }
}