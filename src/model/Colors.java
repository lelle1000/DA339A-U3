package model;

/** 
 * All the colors a Motorcycle can have.
 * Each color excpet uncolored adds an additional price.
 * The enum is responsible for knowing price of each color.
 * @author Linus
*/
public enum Colors {
    black(3000),
    white(2500),
    green(2000),
    pink(1500),
    uncolored(0);

    private final int price;

    /**
     * Creates a color with an additional price.
     * @param price the extra cost in Swedish crowns that this color adds to a motorcycle.
     * @author Linus
     */
    Colors(int price) {
        this.price = price;
    }

    /**
     * Returns the additional price of the color
     * @return the price in Swedish crowns
     * @author Linus
     */
    public int getPrice() {
        return price;
    }
}