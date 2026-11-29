package model;

/**
 * A motorcycle in the store. The price is caluclated from the mc-type, its engine size and colors.
 * @author Linus & Yehor
 */
public class Motorcycles extends Items {
    
    private MCTypes type;
    private Colors color1;
    private Colors color2;
    private int engineSizeInCC;

    /**
     * Creates a new motorcycle and calculates its price
     * @param product name of the motorcycle (Inherited from @Items)
     * @param engineSizeInCC the engine size in cubic centimeters. Negative values set to 0.
     * @param type the type of motorcycle. If null, enum @Normal from MCTypes is used.
     * @param color1 the first color. If its null, enum @uncolored from Colors is used.
     * @param color2 the first second. If its null, enum @uncolored from Colors is used.
     * @author Linus & Yehor
     */
    public Motorcycles(String productName, int engineSizeInCC, MCTypes type, Colors color1, Colors color2) {
        super(productName, 0);
        setType(type);
        setColors(color1, color2);
        setEngineSizeInCC(engineSizeInCC);
        setPrice(calculatePrice());
    }

    /**
     * Returns the type of the motorcycle
     * @return the motorcycle type
     * @author Linus & Yehor
     */
    public MCTypes getType() {
        return type;
    }

    /**
     * Returns the type of the motorcycle
     * @param type sets the new type. If null, enum Normal from @MCTypes is used.
     * @author Linus & Yehor
     */
    public void setType(MCTypes type) {
        this.type = (type == null) ? MCTypes.normal : type;
    }

    /**
     * Returns the first clor of the motorcycle
     * @return the first color
     * @author Linus & Yehor
     */
    public Colors getColor1() {
        return color1;
    }

    /**
     * Returns the second clor of the motorcycle
     * @return the second color
     * @author Linus & Yehor
     */
    public Colors getColor2() {
        return color2;
    }

    /**
     * Sets both colors of the motorcycle
     * @param color1 the first color. If null, enum uncolored from @Colors is used.
     * @param color2 the second color. If null, enum uncolored from @Colors is used.
     * @author Linus & Yehor
     */
    public void setColors (Colors color1, Colors color2) {
        this.color1 = (color1 == null) ? Colors.uncolored : color1;
        this.color2 = (color2 == null) ? Colors.uncolored : color2;
    }

    /**
     * Returns the engine size of the motorcycle.
     * @return the engine size in cubic centimeters
     * @author Linus & Yehor
     */
    public int getEngineSizeInCC() {
        return engineSizeInCC;
    }

    /**
     * Seths the engine size of the motorcycle
     * @param engineSizeInCC the new engine size in cubic centimeters. Negative values set to 0.
     * @author Linus & Yehor
     */
    public void setEngineSizeInCC(int engineSizeInCC) {
        this.engineSizeInCC = (engineSizeInCC < 0) ? 0 : engineSizeInCC;
    }

    /**
     * Calculates the price of the motorcycle. The price is the sum of its enum type. 
     * The extra cost is 30 Swedish crowns per cubic centimeter
     * of the engine size
     * @return the caluclated price in Swedish crowns
     * @author Linus & Yehor
     */
    @Override
    public int calculatePrice() {
        int color1PriceDifference = colorCost(color1);
        int color2PriceDifference = colorCost(color2);
        int typeCost = 0;
        int enginePricePerCC = 30;

        if(getType() != null) {
            switch (getType()) {
            case Naked:
                typeCost = getType().getPrice();
                break;
            case Cruiser:
                typeCost = getType().getPrice();
                break;
            case Sporting:
                typeCost = getType().getPrice();
                break;
            case Touring:
                typeCost = getType().getPrice();
                break;
            default:
                typeCost = getType().getPrice();
            }
        }

        return color1PriceDifference + color2PriceDifference + typeCost + (enginePricePerCC * getEngineSizeInCC());
    };

    /**
     * Returns the extra cost of a given color
     * @param color the color to get the cost for. If null return 0
     * @return the cost of the color in Swedish crowns
     * @author Linus & Yehor
     */
    private int colorCost(Colors color) {
        if (color == null) {
            return 0;
        }

        switch (color) {
            case black:
                return color.getPrice();
            case white:
                return color.getPrice();
            case green:
                return color.getPrice();
            case pink:
                return color.getPrice();
            default:
                return color.getPrice();
        }
    }

    /**
     * Returns the stringified representation of the motorcycle object
     * @return a string with name, engine size, type, color and price.
     * @author Linus & Yehor
     */
    @Override
    public String toString() {
        String name = getProductName();
        int cc = getEngineSizeInCC();
        MCTypes type = getType();
        Colors color1 = getColor1();
        Colors color2 = getColor2();
        int price = calculatePrice();

        return name + ", size: " + cc + "cc, " + "type: " + type + ", " + color1 + ", " + color2 + ", " + "price: " + price + "kr"; 
    }


}