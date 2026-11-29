package model;

public abstract class Items {
    private String productName;
    private int price;

    public Items(String productName, int price) {
        setProductName(productName);
        setPrice(price);
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = (productName == null) ? "Not set" : productName;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = (price < 0) ? 0 : price;
    }

    public abstract int calculatePrice();

    @Override
    public String toString() {
        return productName;
    }

}