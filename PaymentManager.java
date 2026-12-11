package PaymentManagement;

import java.util.ArrayList;

public class PaymentManager {

    private ArrayList<Payment> payments;

    public PaymentManager() {
        payments = new ArrayList<>();
    }
    public boolean registerPayment(Payment payment, double amount) {

        if (payment.processPayment(amount)) {
            if (!payments.contains(payment)) {
                payments.add(payment);
            }
            return true;
        }
        return false;
    }
    public double calculateTotalAmount() {

        if (payments.isEmpty()) {
            return 0;
        }
        return payments.get(0).getTotalAmount();
    }
    public double calculatePaidAmount() {

        if (payments.isEmpty()) {
            return 0;
        }
        return payments.get(0).getPaidAmount();
    }
    public double calculateRemainingAmount() {

        if (payments.isEmpty()) {
            return 0;
        }
        return payments.get(0).calcRemaining();
    }
   public String generateReceipt() {

    if (payments.isEmpty()) {
        return "No payment registered.";
    }

    Payment payment = payments.get(0);

    String receipt = "----- PAYMENT RECEIPT -----\n";

    receipt += "Payment ID: " + payment.getPaymentId() + "\n";
    receipt += "Order ID: " + payment.getOrderId() + "\n";
    receipt += "Payment Type: " + payment.getPaymentType() + "\n";
    receipt += "Total Amount: " + calculateTotalAmount() + "\n";
    receipt += "Paid Amount: " + calculatePaidAmount() + "\n";
    receipt += "Remaining Amount: " + calculateRemainingAmount() + "\n";
    receipt += "Payment Date: " + payment.getPaymentDate();

    return receipt;
   }
}