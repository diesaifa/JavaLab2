package model;

public class CorporateSubscription extends CloudStorage {

    private final int activeLicensesCount;

    // Конструктор корпоративной подписки
    public CorporateSubscription(String name, double basePrice,
                                 String storageSize, int activeLicensesCount) {
        super(name, basePrice, storageSize);

        if (activeLicensesCount < 1) {
            System.out.println("Предупреждение: некорректное количество лицензий.");
            System.out.println("Установлено минимальное количество: 1.");
            this.activeLicensesCount = 1;
        } else {
            this.activeLicensesCount = activeLicensesCount;
        }
    }

    // Геттер количества лицензий
    public int getActiveLicensesCount() {
        return activeLicensesCount;
    }

    // Расчёт стоимости корпоративной подписки
    @Override
    public double calculateBillingPrice() {
        return calculateTariffPrice() * activeLicensesCount;
    }
}