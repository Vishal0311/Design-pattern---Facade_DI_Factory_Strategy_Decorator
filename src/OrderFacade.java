public class OrderFacade {
    private InventoryService inventoryService;
    private DiscountService discountService;
    private PaymentService paymentService;

    public OrderFacade(InventoryService inventoryService, DiscountService discountService, PaymentService paymentService) {
        this.inventoryService = inventoryService;
        this.discountService = discountService;
        this.paymentService = paymentService;
    }



    public double addDiscount(double amount){
        Discount discount = new BasicDiscount();
        Discount discount1 = new FestiveDiscount(discount,10000);
        return discount1.discount(amount);
    }

    public void placeOrder(String productName, int quantity){
        inventoryService.removeQuantity(productName, quantity);
        if(inventoryService.checkAvailability(productName,quantity)){
            double price = inventoryService.getPrice(productName)*quantity;
            if(price==0){
                System.out.println("Please come back later");
                return;
            }
            double finalPrice = addDiscount(price);
            paymentService.pay(finalPrice);
        }
    }


}
