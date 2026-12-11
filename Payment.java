package PaymentManagement;

public abstract class Payment implements PaymentMethod {
    private int payment_Id;
    private int order_Id;
    private double totalAmount;
    private double paidAmount;
    private String paymentDate;

    public Payment() {
    }
    public Payment(int payment_Id, int order_Id, double totalAmount, double paidAmount, String paymentDate) {
        this.payment_Id = payment_Id;
        this.order_Id = order_Id;
        this.totalAmount = totalAmount;
        this.paidAmount = paidAmount;
        this.paymentDate = paymentDate;
    }
    public void setPaidAmount(double paidAmount){
        this.paidAmount=paidAmount;
    }
    public int getPaymentId(){
        return payment_Id;
    }
    public int getOrderId(){
        return order_Id;
    }
    public double getTotalAmount(){
        return totalAmount;
    }
    public double getPaidAmount(){
        return paidAmount;
    }
    public String getPaymentDate(){
        return paymentDate;
    }
    public double calcRemaining(){
        return totalAmount-paidAmount;
    }
    public abstract String getPaymentType();

}
