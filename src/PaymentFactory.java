public class PaymentFactory {


    public static Payment createPayment(PaymentType type){
       return switch (type){

           case UPI -> new UPIPayment();
           case CARD -> new CardPayment();
           case CASH -> new CashPayment();
       };
   }


}
