public class Inventory {
    private String productName;
    private int availableQuantity;
    private double price;

    public Inventory(String productName, int availableQuantity, double price) {
        this.productName = productName;
        this.availableQuantity = availableQuantity;
        this.price = price;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public String getProductName() {
        return productName;
    }


    public int getAvailableQuantity() {
        return availableQuantity;
    }

    // if new stocks came in
    public void setAvailableQuantity(int availableQuantity) {
        this.availableQuantity = this.availableQuantity + availableQuantity;
    }

    public boolean checkAvailability(int orderQuantity){
        return availableQuantity >= orderQuantity;
    }


    public void removeQuantity( int quantity) {
        this.availableQuantity = this.availableQuantity - quantity;
    }
}
