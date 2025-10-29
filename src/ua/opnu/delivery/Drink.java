package ua.opnu.delivery;

public class Drink extends Product implements Discountable {
    private boolean isCold;

    public Drink(String name, double price, boolean isCold) {
        super(name, price);
        this.isCold = isCold;
    }

    public boolean isCold() { return isCold; }

    @Override
    public String getInfo() {
        String temp = isCold ? "cold" : "hot";
        return name + " [" + temp + "] - " + price + " UAH";
    }

    @Override
    public double applyDiscount(double percent) {
        return price - (price * percent / 100.0);
    }
}
