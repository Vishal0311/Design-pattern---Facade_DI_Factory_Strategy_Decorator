import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        System.out.println("WELCOME!!!");
//        Laptop: 10 available, request 2 → entire order should succeed.
//        Mouse: 0 available, request 1 → order should stop immediately.

        Inventory inventory1 = new Inventory("Laptop",10,150000);
        Inventory inventory2 = new Inventory("Mouse",0,500);
        Inventory inventory3 = new Inventory("Keyboard",5,2000);
        Inventory inventory4 = new Inventory("Monitor",3,300000);
        HashMap<String , Inventory> map = new HashMap<>();
        map.put("Laptop", inventory1);
        map.put("Mouse", inventory2);
        map.put("Keyboard", inventory3);
        map.put("Monitor", inventory4);
        InventoryService inventoryService = new InventoryService(map);
        DiscountService discountService = new DiscountService(inventory1);
        PaymentService paymentService = new PaymentService(PaymentType.CASH);
        OrderFacade orderFacade = new OrderFacade(inventoryService,discountService,paymentService);
        orderFacade.placeOrder("Laptop",8);
        orderFacade.placeOrder("Mouse",2);
        orderFacade.placeOrder("Keyboard",6);

    }
}