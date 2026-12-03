public class BasicDiscount implements Discount{
    @Override
    public double discount(double amount) {
        return amount;
    }
}
