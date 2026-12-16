public class BackupOption {

    private final String name;
    private double price;

    // Полный конструктор
    public BackupOption(String name, double price) {
        this.name = name;
        setPrice(price);
    }

    // Геттер наименования
    public String getName() {
        return name;
    }

    // Геттер стоимости
    public double getPrice() {
        return price;
    }

    // Сеттер стоимости с валидацией
    public void setPrice(double price) {
        if (price < 0 || !Double.isFinite(price)) {
            throw new IllegalArgumentException("Некорректная стоимость.");
        }

        this.price = price;
    }
}