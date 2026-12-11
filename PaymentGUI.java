package PaymentManagement;

import javax.swing.*;
import java.awt.*;

public class PaymentGUI extends JFrame {

    private JTextField orderIDField;
    private JTextField totalAmountField;
    private JTextField paidAmountField;

    private JComboBox<String> paymentTypeBox;

    private JButton payButton;
    private JButton receiptButton;

    private PaymentManager manager;
    private Payment currentPayment;

    public PaymentGUI() {

        manager = new PaymentManager();
        currentPayment = null;

        setTitle("Payment Management");
        setSize(450, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 2, 10, 10));

        panel.setBorder(
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        // Order ID
        panel.add(new JLabel("Order ID:"));
        orderIDField = new JTextField();
        panel.add(orderIDField);

        // Total Amount
        panel.add(new JLabel("Total Amount:"));
        totalAmountField = new JTextField();
        panel.add(totalAmountField);

        // Paid Amount
        panel.add(new JLabel("Paid Amount:"));
        paidAmountField = new JTextField();
        panel.add(paidAmountField);

        // Payment Type
        panel.add(new JLabel("Payment Type:"));

        String[] types = {"Cash", "Card"};
        paymentTypeBox = new JComboBox<>(types);
        panel.add(paymentTypeBox);

        // Buttons
        payButton = new JButton("Pay");
        receiptButton = new JButton("Generate Receipt");

        panel.add(payButton);
        panel.add(receiptButton);

        // Pay Button
        payButton.addActionListener(e -> {

            try {

                int orderID = Integer.parseInt(
                    orderIDField.getText()
                );

                double total = Double.parseDouble(
                    totalAmountField.getText()
                );

                double amount = Double.parseDouble(
                    paidAmountField.getText()
                );

                Payment payment = currentPayment;

                if (payment == null) {

                    if (paymentTypeBox.getSelectedItem().equals("Cash")) {

                        payment = new CashPayment(
                            1, orderID, total, 0,
                            java.time.LocalDate.now().toString()
                        );

                    } else {

                        payment = new CardPayment(
                            1, orderID, total, 0,
                            java.time.LocalDate.now().toString()
                        );
                    }
                }
                if (manager.registerPayment(payment, amount)) {

                    currentPayment = payment;

                    JOptionPane.showMessageDialog(
                        this,
                        "Payment Successful!"
                    );

                    paidAmountField.setText("");

                } else {

                    JOptionPane.showMessageDialog(
                        this,
                        "Invalid Amount!"
                    );
                }
            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                    this,
                    "Please enter valid numbers."
                );
            }
        });
        receiptButton.addActionListener(e -> {

            String receipt = manager.generateReceipt();

            JOptionPane.showMessageDialog(
                this,
                receipt,
                "Payment Receipt",
                JOptionPane.INFORMATION_MESSAGE
            );
        });
        add(panel);
        setVisible(true);
    }
}