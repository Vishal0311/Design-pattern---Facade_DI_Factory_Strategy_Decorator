public abstract class DiscountDecorator implements Discount{
    protected Discount discount;
    DiscountDecorator(Discount discount){
        this.discount = discount;
    }
}
