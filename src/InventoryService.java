import java.util.HashMap;

public class InventoryService {
    private final HashMap<String,Inventory> inventoryMap;
    public InventoryService(HashMap<String,Inventory> inventoryMap){
        this.inventoryMap = inventoryMap;
    }

    public boolean checkAvailability(String productName, int orderQuantity){
        Inventory inventory = inventoryMap.get(productName);
        if(inventory==null) return false;
        return inventory.checkAvailability(orderQuantity);
    }

    public void addProduct(String productName, int quantity, double price){
        Inventory inventory = inventoryMap.get(productName);
        if(inventory==null){
            inventoryMap.put(productName,new Inventory(productName,quantity,price));
        }
        else{
            int availableQuantity = inventory.getAvailableQuantity();
            inventoryMap.putIfAbsent(productName, new Inventory(productName,availableQuantity+quantity,price));
        }
        System.out.println(productName+" added to inventory. Total quantity: "+inventoryMap.get(productName).getAvailableQuantity());
    }

    public void removeQuantity(String productName, int quantity){
        Inventory inventory = inventoryMap.get(productName);
        if(inventory==null || !inventory.checkAvailability(quantity)){
            System.out.println(productName + " is Out Of Stock");
        }
        else{
            inventory.removeQuantity(quantity);
            System.out.println(productName + " dispatched");
        }
    }
    public double getPrice(String productName){
        Inventory inventory = inventoryMap.get(productName);
        return inventory.getPrice();




    }
}
