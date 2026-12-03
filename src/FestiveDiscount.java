public class FestiveDiscount extends DiscountDecorator{
    private final double discountAmt;
    FestiveDiscount(Discount discount, double discountAmt) {
        super(discount);
        this.discountAmt = discountAmt;
    }

    @Override
    public double discount(double amount) {
        return discount.discount(amount)-discountAmt;
    }
}
