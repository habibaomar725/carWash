import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class CarWashApp extends JFrame {
    private ServiceManager manager;

    private JTextField nameField;
    private JTextField priceField;
    private JTextField durationField;
    private JTextField searchField;

    private JTable serviceTable;
    private DefaultTableModel tableModel;

    private Service selectedService;

    public CarWashApp() {
        manager = new ServiceManager();

        setTitle("Car Wash - Service Management");
        setSize(850, 570);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        createInterface();
        showServices(manager.getServices());
    }

    private void createInterface() {
        setLayout(new BorderLayout(10, 10));

        JLabel title = new JLabel("Car Wash - Service Management", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setBorder(BorderFactory.createEmptyBorder(15, 5, 10, 5));
        add(title, BorderLayout.NORTH);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(5, 15, 15, 15));

        JPanel formPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Service Information"));

        nameField = new JTextField();
        priceField = new JTextField();
        durationField = new JTextField();

        formPanel.add(new JLabel("Service Name:"));
        formPanel.add(nameField);

        formPanel.add(new JLabel("Price (EGP):"));
        formPanel.add(priceField);

        formPanel.add(new JLabel("Duration (minutes):"));
        formPanel.add(durationField);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 8));

        JButton addButton = new JButton("Add Service");
        JButton updateButton = new JButton("Update Service");
        JButton deleteButton = new JButton("Delete Service");
        JButton clearButton = new JButton("Clear");

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);

        JPanel topPanel = new JPanel(new BorderLayout(5, 5));
        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.add(new JLabel("Search by service name:"));

        searchField = new JTextField(20);
        searchPanel.add(searchField);

        JButton searchButton = new JButton("Search");
        JButton showAllButton = new JButton("Show All");
        searchPanel.add(searchButton);
        searchPanel.add(showAllButton);

        String[] columns = {"Service Name", "Price (EGP)", "Duration (minutes)"};

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        serviceTable = new JTable(tableModel);
        serviceTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        serviceTable.setRowHeight(25);

        JScrollPane scrollPane = new JScrollPane(serviceTable);

        JPanel tablePanel = new JPanel(new BorderLayout(5, 5));
        tablePanel.setBorder(BorderFactory.createTitledBorder("Available Services"));
        tablePanel.add(searchPanel, BorderLayout.NORTH);
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(tablePanel, BorderLayout.CENTER);

        add(mainPanel, BorderLayout.CENTER);

        addButton.addActionListener(e -> addService());
        updateButton.addActionListener(e -> updateService());
        deleteButton.addActionListener(e -> deleteService());
        clearButton.addActionListener(e -> clearForm());
        searchButton.addActionListener(e -> searchServices());
        showAllButton.addActionListener(e -> {
            searchField.setText("");
            showServices(manager.getServices());
        });

        serviceTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int row = serviceTable.getSelectedRow();

                if (row >= 0) {
                    String serviceName = tableModel.getValueAt(row, 0).toString();
                    selectedService = manager.findService(serviceName);

                    if (selectedService != null) {
                        nameField.setText(selectedService.getName());
                        priceField.setText(String.valueOf(selectedService.getPrice()));
                        durationField.setText(String.valueOf(selectedService.getDuration()));
                    }
                }
            }
        });
    }

    private void addService() {
        String name = nameField.getText().trim();

        if (name.isEmpty()) {
            showError("Please enter the service name.");
            return;
        }

        try {
            double price = Double.parseDouble(priceField.getText().trim());
            int duration = Integer.parseInt(durationField.getText().trim());

            if (price < 0 || duration <= 0) {
                showError("Price must be zero or more, and duration must be greater than zero.");
                return;
            }

            Service service = new Service(name, price, duration);

            if (manager.addService(service)) {
                showServices(manager.getServices());
                clearForm();
                JOptionPane.showMessageDialog(this, "Service added successfully.");
            } else {
                showError("A service with this name already exists.");
            }

        } catch (NumberFormatException ex) {
            showError("Enter a valid number for price and duration.");
        }
    }

    private void updateService() {
        if (selectedService == null) {
            showError("Please select a service from the table first.");
            return;
        }

        String name = nameField.getText().trim();

        if (name.isEmpty()) {
            showError("Please enter the service name.");
            return;
        }

        try {
            double price = Double.parseDouble(priceField.getText().trim());
            int duration = Integer.parseInt(durationField.getText().trim());

            if (price < 0 || duration <= 0) {
                showError("Price must be zero or more, and duration must be greater than zero.");
                return;
            }

            if (manager.updateService(selectedService, name, price, duration)) {
                showServices(manager.getServices());
                clearForm();
                JOptionPane.showMessageDialog(this, "Service updated successfully.");
            } else {
                showError("Another service already uses this name.");
            }

        } catch (NumberFormatException ex) {
            showError("Enter a valid number for price and duration.");
        }
    }

    private void deleteService() {
        if (selectedService == null) {
            showError("Please select a service from the table first.");
            return;
        }

        int answer = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete " + selectedService.getName() + "?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (answer == JOptionPane.YES_OPTION) {
            manager.deleteService(selectedService);
            showServices(manager.getServices());
            clearForm();
            JOptionPane.showMessageDialog(this, "Service deleted successfully.");
        }
    }

    private void searchServices() {
        String keyword = searchField.getText().trim();
        ArrayList<Service> result = manager.searchServices(keyword);
        showServices(result);
    }

    private void showServices(ArrayList<Service> services) {
        tableModel.setRowCount(0);

        for (Service service : services) {
            Object[] row = {
                    service.getName(),
                    service.getPrice(),
                    service.getDuration()
            };

            tableModel.addRow(row);
        }
    }

    private void clearForm() {
        nameField.setText("");
        priceField.setText("");
        durationField.setText("");
        selectedService = null;
        serviceTable.clearSelection();
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Input Error",
                JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CarWashApp app = new CarWashApp();
            app.setVisible(true);
        });
    }
}
