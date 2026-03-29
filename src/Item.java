public abstract class Item {
    private final String itemID;
    private String itemName;
    private double itemCurrentPrice;
    private String userCurrentMaxPrice = "Unknown";

    public Item(String itemID ,String itemName, double itemCurrentPrice) {
        this.itemID = itemID;
        this.itemName = itemName;
        this.itemCurrentPrice = itemCurrentPrice;
    }

    public String getItemID() {
        return this.itemID;
    }

    public String getItemName() {
        return this.itemName;
    }

    public double getItemCurrentPrice() {
        return this.itemCurrentPrice;
    }

    public String getUserCurrentMaxPrice() {
        return this.userCurrentMaxPrice;
    }

    public void setUserCurrentMaxPrice(String userCurrentMaxPrice) {
        this.userCurrentMaxPrice = userCurrentMaxPrice;
    }


}
