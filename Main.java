package PaymentManagement;

public class Main {
    public static void main(String[] args) {
       /*  Payment payment1 = new CardPayment(1, 101, 500.0, 300.0, "2024-06-01");
        System.out.println("Payment ID: " + payment1.getPaymentId());
        System.out.println("Order ID: " + payment1.getOrderId());
        System.out.println("Total Amount: " + payment1.getTotalAmount());
        System.out.println("Paid Amount: " + payment1.getPaidAmount());
        System.out.println("Payment Date: " + payment1.getPaymentDate());
        System.out.println("Remaining Amount: " + payment1.calcRemaining());*/
        new PaymentGUI();
    }
    
}
