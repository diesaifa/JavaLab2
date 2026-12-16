package model;

public class BackupOption {

    private final String name;
    private double price;

    public BackupOption(String name, double price) {
        this.name = name;
        setPrice(price);
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price < 0 || !Double.isFinite(price)) {
            throw new IllegalArgumentException("Некорректная стоимость.");
        }

        this.price = price;
    }
}