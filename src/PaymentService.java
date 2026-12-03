public class PaymentService {

    PaymentType paymentType;
    private final Payment payment;
    PaymentService(PaymentType paymentType){
        this.paymentType = paymentType;
        payment = PaymentFactory.createPayment(paymentType);
    }

    public void pay(double amount){
        payment.pay(amount);
    }
}
