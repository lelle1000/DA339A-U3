package model;

public enum Colors {
    black(3000),
    white(2500),
    green(2000),
    pink(1500),
    uncolored(0);

    private final int price;

    Colors(int price) {
        this.price = price;
    }

    public int getPrice() {
        return price;
    }
}