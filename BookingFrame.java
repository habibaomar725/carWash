package carwash.booking;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

/** Simple Swing screen for managing bookings. */
public class BookingFrame extends JFrame {
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    private final BookingManager manager;

    private final JTextField customerIdField = new JTextField();
    private final JTextField vehiclePlateField = new JTextField();
    private final JTextField employeeIdField = new JTextField();
    private final JTextField appointmentField = new JTextField();
    private final JTextField searchField = new JTextField(12);
    private final JComboBox<BookingStatus> statusCombo = new JComboBox<BookingStatus>(BookingStatus.values());
    private final JLabel servicesLabel = new JLabel("Selected services: 0");

    private final DefaultTableModel tableModel = new DefaultTableModel(
            new Object[]{"Booking ID", "Customer ID", "Vehicle Plate", "Employee ID", "Appointment", "Services", "Total (EGP)", "Status"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable table = new JTable(tableModel);
    private final ArrayList<BookingItem> selectedServices = new ArrayList<BookingItem>();
    private int selectedBookingId = -1;

    public BookingFrame() throws IOException {
        super("Car Wash - Booking Management");
        manager = new BookingManager("data/bookings.txt");
        buildScreen();
        refreshTable(manager.getAllBookings());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 650);
        setLocationRelativeTo(null);
    }

    private void buildScreen() {
        setLayout(new BorderLayout(10, 10));

        JLabel title = new JLabel("Car Wash - Booking Management", JLabel.CENTER);
        title.setFont(title.getFont().deriveFont(22.0f));
        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setBorder(BorderFactory.createEmptyBorder(12, 10, 5, 10));
        titlePanel.add(title, BorderLayout.CENTER);
        add(titlePanel, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(0, 2, 8, 8));
        formPanel.setBorder(BorderFactory.createTitledBorder("Booking Information"));
        formPanel.add(new JLabel("Customer ID:"));
        formPanel.add(customerIdField);
        formPanel.add(new JLabel("Vehicle Plate:"));
        formPanel.add(vehiclePlateField);
        formPanel.add(new JLabel("Employee ID:"));
        formPanel.add(employeeIdField);
        formPanel.add(new JLabel("Appointment (yyyy-MM-dd HH:mm):"));
        formPanel.add(appointmentField);
        formPanel.add(new JLabel("Booking Status:"));
        formPanel.add(statusCombo);
        formPanel.add(servicesLabel);

        JButton addServiceButton = new JButton("Add Service");
        JButton removeServiceButton = new JButton("Remove Last Service");
        JPanel servicePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        servicePanel.add(addServiceButton);
        servicePanel.add(removeServiceButton);
        formPanel.add(servicePanel);

        JButton addButton = new JButton("Add Booking");
        JButton updateButton = new JButton("Update Booking");
        JButton deleteButton = new JButton("Delete Booking");
        JButton clearButton = new JButton("Clear");
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 8));
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 5));
        searchPanel.setBorder(BorderFactory.createTitledBorder("Search Bookings"));
        searchPanel.add(new JLabel("Search by Booking ID:"));
        searchPanel.add(searchField);
        JButton searchButton = new JButton("Search");
        JButton showAllButton = new JButton("Show All");
        searchPanel.add(searchButton);
        searchPanel.add(showAllButton);

        JPanel upperPanel = new JPanel(new BorderLayout(5, 5));
        upperPanel.setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 12));
        upperPanel.add(formPanel, BorderLayout.CENTER);
        upperPanel.add(buttonPanel, BorderLayout.SOUTH);

        JPanel tablePanel = new JPanel(new BorderLayout(5, 5));
        tablePanel.setBorder(BorderFactory.createTitledBorder("All Bookings"));
        tablePanel.add(searchPanel, BorderLayout.NORTH);
        tablePanel.add(new JScrollPane(table), BorderLayout.CENTER);
        tablePanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(0, 12, 12, 12),
                BorderFactory.createTitledBorder("All Bookings")));

        JPanel centerPanel = new JPanel(new BorderLayout(8, 8));
        centerPanel.add(upperPanel, BorderLayout.NORTH);
        centerPanel.add(tablePanel, BorderLayout.CENTER);
        add(centerPanel, BorderLayout.CENTER);

        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() >= 0) {
                loadSelectedRow();
            }
        });

        addServiceButton.addActionListener(e -> addService());
        removeServiceButton.addActionListener(e -> removeLastService());
        addButton.addActionListener(e -> createBooking());
        updateButton.addActionListener(e -> updateSelectedBooking());
        deleteButton.addActionListener(e -> deleteSelectedBooking());
        clearButton.addActionListener(e -> clearForm());
        searchButton.addActionListener(e -> searchBooking());
        showAllButton.addActionListener(e -> {
            searchField.setText("");
            refreshTable(manager.getAllBookings());
        });
    }

    private void addService() {
        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField priceField = new JTextField();
        JTextField durationField = new JTextField();

        JPanel panel = new JPanel(new GridLayout(0, 2, 5, 5));
        panel.add(new JLabel("Service ID:"));
        panel.add(idField);
        panel.add(new JLabel("Service Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Price (EGP):"));
        panel.add(priceField);
        panel.add(new JLabel("Duration (minutes):"));
        panel.add(durationField);

        int result = JOptionPane.showConfirmDialog(this, panel, "Add Service", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            try {
                BookingItem item = new BookingItem(
                        Integer.parseInt(idField.getText().trim()),
                        nameField.getText().trim(),
                        Double.parseDouble(priceField.getText().trim()),
                        Integer.parseInt(durationField.getText().trim()));
                selectedServices.add(item);
                updateServicesLabel();
            } catch (NumberFormatException ex) {
                showError("Enter valid numbers for service ID, price and duration.");
            } catch (IllegalArgumentException ex) {
                showError(ex.getMessage());
            }
        }
    }

    private void removeLastService() {
        if (selectedServices.size() > 0) {
            selectedServices.remove(selectedServices.size() - 1);
            updateServicesLabel();
        } else {
            showError("There are no services to remove.");
        }
    }

    private void createBooking() {
        try {
            Booking booking = manager.createBooking(
                    readPositiveInt(customerIdField, "Customer ID"),
                    vehiclePlateField.getText(),
                    readPositiveInt(employeeIdField, "Employee ID"),
                    selectedServices,
                    LocalDateTime.parse(appointmentField.getText().trim(), DATE_FORMAT));
            JOptionPane.showMessageDialog(this, "Booking added successfully. Booking ID: " + booking.getBookingId());
            clearForm();
            refreshTable(manager.getAllBookings());
        } catch (DateTimeParseException ex) {
            showError("Appointment format must be yyyy-MM-dd HH:mm");
        } catch (Exception ex) {
            showError(ex.getMessage());
        }
    }

    private void updateSelectedBooking() {
        if (selectedBookingId == -1) {
            showError("Select a booking from the table first.");
            return;
        }
        try {
            Booking booking = new Booking(selectedBookingId,
                    readPositiveInt(customerIdField, "Customer ID"),
                    vehiclePlateField.getText(),
                    readPositiveInt(employeeIdField, "Employee ID"),
                    selectedServices,
                    LocalDateTime.parse(appointmentField.getText().trim(), DATE_FORMAT),
                    (BookingStatus) statusCombo.getSelectedItem());
            manager.updateBooking(booking);
            refreshTable(manager.getAllBookings());
            JOptionPane.showMessageDialog(this, "Booking updated successfully.");
        } catch (DateTimeParseException ex) {
            showError("Appointment format must be yyyy-MM-dd HH:mm");
        } catch (Exception ex) {
            showError(ex.getMessage());
        }
    }

    private void deleteSelectedBooking() {
        if (selectedBookingId == -1) {
            showError("Select a booking from the table first.");
            return;
        }
        int answer = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete this booking?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (answer == JOptionPane.YES_OPTION) {
            try {
                manager.deleteBooking(selectedBookingId);
                clearForm();
                refreshTable(manager.getAllBookings());
            } catch (Exception ex) {
                showError(ex.getMessage());
            }
        }
    }

    private void searchBooking() {
        try {
            int id = Integer.parseInt(searchField.getText().trim());
            Booking booking = manager.findBooking(id);
            if (booking == null) {
                showError("Booking not found.");
            } else {
                ArrayList<Booking> result = new ArrayList<Booking>();
                result.add(booking);
                refreshTable(result);
            }
        } catch (NumberFormatException ex) {
            showError("Enter a valid Booking ID.");
        }
    }

    private void loadSelectedRow() {
        int row = table.convertRowIndexToModel(table.getSelectedRow());
        selectedBookingId = Integer.parseInt(tableModel.getValueAt(row, 0).toString());
        Booking booking = manager.findBooking(selectedBookingId);
        if (booking != null) {
            customerIdField.setText(String.valueOf(booking.getCustomerId()));
            vehiclePlateField.setText(booking.getVehiclePlate());
            employeeIdField.setText(String.valueOf(booking.getEmployeeId()));
            appointmentField.setText(booking.getAppointment().format(DATE_FORMAT));
            statusCombo.setSelectedItem(booking.getStatus());
            selectedServices.clear();
            selectedServices.addAll(booking.getItems());
            updateServicesLabel();
        }
    }

    private void refreshTable(List<Booking> bookings) {
        tableModel.setRowCount(0);
        for (Booking booking : bookings) {
            tableModel.addRow(new Object[]{
                booking.getBookingId(),
                booking.getCustomerId(),
                booking.getVehiclePlate(),
                booking.getEmployeeId(),
                booking.getAppointment().format(DATE_FORMAT),
                booking.getItems().size(),
                String.format("%.2f", booking.calculateTotal()),
                booking.getStatus()
            });
        }
    }

    private void clearForm() {
        customerIdField.setText("");
        vehiclePlateField.setText("");
        employeeIdField.setText("");
        appointmentField.setText("");
        statusCombo.setSelectedItem(BookingStatus.WAITING);
        selectedServices.clear();
        selectedBookingId = -1;
        table.clearSelection();
        updateServicesLabel();
    }

    private int readPositiveInt(JTextField field, String fieldName) {
        int value = Integer.parseInt(field.getText().trim());
        if (value <= 0) {
            throw new IllegalArgumentException(fieldName + " must be greater than zero.");
        }
        return value;
    }

    private void updateServicesLabel() {
        servicesLabel.setText("Selected services: " + selectedServices.size());
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this,
                message == null ? "Unexpected error." : message,
                "Input Error", JOptionPane.ERROR_MESSAGE);
    }
}
