public class DiscountService {


    private Inventory inventory;
    DiscountService(Inventory inventory){
        this.inventory = inventory;
    }

    public double applyDiscount(double amount){
        double price = inventory.getPrice();
        if(amount>price){
            throw new IllegalArgumentException("Discount cannot be more than price");
        }
        return price - amount;
    }


}
