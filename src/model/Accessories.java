package model;

/**
 * An accesory in the store for example helmet and bag.
 * The price of an accessory is simply its fixed price
 * @author Yehor
*/

public class Accessories extends Items {

    /**
     * Creates a new accessory.
     * @param productName name of the accessory (Inherited from @Items)
     * @param price the price of the accessory (Inherited from @Items)
     * @author Yehor
     */
    public Accessories(String productName, int price) {
        super(productName, price);
    }

    /**
     * Caluclates the price of the accessory, which is its fixed price.
     * @return the price in Swedish crowns
     * @author Yehor
     */
    @Override 
    public int calculatePrice() {
        return getPrice();
    }

    /**
     * Returns stringified representation of accessory data
     * @return the name and price
     * @author Yehor
     */
    @Override
    public String toString() {
        return getProductName() + ", " + calculatePrice() + "kr";
    }
}