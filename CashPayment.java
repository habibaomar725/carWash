package PaymentManagement;

public class CashPayment extends Payment {
    public CashPayment(int payment_Id, int order_Id, double totalAmount, double paidAmount, String paymentDate) {
        super(payment_Id, order_Id, totalAmount, paidAmount, paymentDate);
    }

    @Override
    public boolean processPayment(double amount) {
        if (amount >= 0 && amount <= calcRemaining()) {
            setPaidAmount(getPaidAmount() + amount);
            return true;
        }
        return false;
    }
    @Override 
    public String getPaymentType(){
        return "Cash";
    }
}
