package model;

public class Accessories extends Items {
    public Accessories(String productName, int price) {
        super(productName, price);
    }

    @Override 
    public int calculatePrice() {
        return getPrice();
    }

    @Override
    public String toString() {
        return getProductName() + ", " + calculatePrice() + "kr";
    }
}