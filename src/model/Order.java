package model;

import java.util.ArrayList;

public class Order {
    private int orderId;
    private ArrayList<Items> items;

    public Order(int orderId) {
        this.orderId = orderId;
        this.items = new ArrayList<>();
    }

    public ArrayList<Items> getitems() {
        return items;
    }

    public int getOrderId() {
        return orderId;
    }

    public void additem(Items item) {
        if (item != null) {
            items.add(item);
        }
    }

    public double calculateCost() {
        double totalCost = 0.0;

        for(Items item : items) {
            totalCost += item.calculatePrice();
        }

        return totalCost;
    }

}
