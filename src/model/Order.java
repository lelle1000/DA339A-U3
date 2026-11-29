package model;

import java.util.ArrayList;

/**
 * Represents an order-object with an id and a list of @Items
 * Connection to Motorcycles and Accessories
 * @author Yehor
*/
public class Order {
    private int orderId;
    private ArrayList<Items> items;

    /**
     * Creates a new, empty order.
     * @param orderId which is the unique id of the order as an int
     * @author Yehor
    */
    public Order(int orderId) {
        this.orderId = orderId;
        this.items = new ArrayList<>();
    }

    /**
     * Returns the item in the order.
     * @return the list of items in the order
     * @author Yehor
    */
    public ArrayList<Items> getitems() {
        return items;
    }

    /**
     * Returns the id of the order.
     * @return the orderId
     * @author Yehor
    */
    public int getOrderId() {
        return orderId;
    }

    /**
     * Adds an item to the order. If it's null it is skipped.
     * @param item, the item to add.
     * @author Yehor
    */
    public void additem(Items item) {
        if (item != null) {
            items.add(item);
        }
    }

    /**
     * Calculate the total cost of all items in the order
     * @return the total cost in Swedish crowns
     * @author Yehor
    */
    public double calculateCost() {
        double totalCost = 0.0;

        for(Items item : items) {
            totalCost += item.calculatePrice();
        }

        return totalCost;
    }

}
