package model;

/**
 * Abstract class for everything that can be sold in the store
 * that also connects to @Order that links up with @Motorcycles and @Accessories.
 * Creates a foundation for what the the other said classes need such as a product
 * name and a price attriibute aswell as an abstract method to calculate prices
 * @author Linus
*/
public abstract class Items {
    private String productName;
    private int price;

    /** 
     * Constructor that creates a new item.
     * @param productName which is the name of the item. Null values are set to string "Not set"
     * @param price which is the price of the item. Neg values are set to 0.
     * @author Linus
    */
    public Items(String productName, int price) {
        setProductName(productName);
        setPrice(price);
    }

    /** 
     * Returns productName.
     * @return the product name.
     * @author Linus
    */
    public String getProductName() {
        return productName;
    }

    /**
     * Sets the name of the product with a tenary operator.
     * @param productName sets the current instance productName to its new value. If it's null becomes String "Not set".
     * @author Linus
    */
    public void setProductName(String productName) {
        this.productName = (productName == null) ? "Not set" : productName;
    }

    /** 
     * Returns price
     * @return the items price.
     * @author Linus
    */
    public int getPrice() {
        return price;
    }

     /**
      * Sets the price of the product with a tenary operator.
      * @param price sets the current instance price to its new value. If it's below 0 becomes int 0.
      * @author Linus
    */
    public void setPrice(int price) {
        this.price = (price < 0) ? 0 : price;
    }

    /** 
     * Caluclates final price of the item. Each subclass decides themselves how its done.
     * @return the caluclated price in Swedish crowns.
     * @author Linus
    */
    public abstract int calculatePrice();

    /**
     * Stringifies the product name.
     * @return the product name.
     * @author Linus
    */
    @Override
    public String toString() {
        return productName + ", price: " + price + "kr";
    }

}