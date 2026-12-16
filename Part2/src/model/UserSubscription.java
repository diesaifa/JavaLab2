package model;

public class UserSubscription extends CloudStorage {

    // Основной конструктор
    public UserSubscription(String name, double basePrice, String storageSize) {
        super(name, basePrice, storageSize);
    }

    // Дополнительный конструктор
    public UserSubscription(String name, double basePrice) {
        super(name, basePrice);
    }

    // Расчёт стоимости подписки физического лица
    @Override
    public double calculateBillingPrice() {
        return calculateTariffPrice();
    }
}