package model;
/** 
 * All the types a motorcycle can have.
 * Each type adds a cost to the total.
 * The enum is responsible for knowing price of each type.
 * @author Yehor
*/
public enum MCTypes {
    Naked(75000),
    Cruiser(120000),
    Sporting(80000),
    Touring(150000), 
    normal(50000);

    private final int price;

    /**
     * Creates a MCType with an additional price.
     * @param price the extra cost in Swedish crowns that this MCType adds to the cost.
     * @author Yehor
     */
    MCTypes(int price) {
        this.price = price;
    }

    /**
     * Returns the additional price of the type
     * @return the price in Swedish crowns
     * @author Yehor
     */
    public int getPrice() {
        return price;
    }
}