package model;

public abstract class CloudStorage {

    private static final double MIN_PRICE = 100.0;

    private final String name;
    private double basePrice;
    private String storageSize;
    private BackupOption appliedOption = null;

    // Основной конструктор
    protected CloudStorage(String name, double basePrice, String storageSize) {
        this.name = name;
        setBasePrice(basePrice);
        setStorageSize(storageSize);
    }

    // Дополнительный конструктор
    protected CloudStorage(String name, double basePrice) {
        this(name, basePrice, "100 ГБ");
    }

    // Геттеры
    public String getName() {
        return name;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public String getStorageSize() {
        return storageSize;
    }

    public BackupOption getAppliedOption() {
        return appliedOption;
    }

    // Проверка базовой стоимости
    public void setBasePrice(double basePrice) {
        if (basePrice <= 0 || !Double.isFinite(basePrice)) {
            System.out.println("Предупреждение: некорректная базовая стоимость.");
            System.out.println("Установлена минимальная стоимость: " + MIN_PRICE);
            this.basePrice = MIN_PRICE;
        } else {
            this.basePrice = basePrice;
        }
    }

    public void setStorageSize(String storageSize) {
        this.storageSize = storageSize;
    }

    // Общий расчёт стоимости тарифа
    protected double calculateTariffPrice() {
        double coefficient = switch (storageSize == null ? "" : storageSize) {
            case "100 ГБ" -> 1.0;
            case "512 ГБ" -> 2.0;
            case "2 ТБ" -> 4.0;
            default -> {
                System.out.println("Предупреждение: неизвестный тариф.");
                System.out.println("Применён стандартный коэффициент 1.0.");
                yield 1.0;
            }
        };

        return basePrice * coefficient;
    }

    // Абстрактный метод расчёта стоимости подписки
    public abstract double calculateBillingPrice();

    // Перегруженные методы из первой части
    public double calculateFinalPrice() {
        return calculateBillingPrice();
    }

    public double calculateFinalPrice(BackupOption option) {
        return enableBackup(option);
    }

    public double calculateFinalPrice(BackupOption option, int frequency) {
        return enableBackup(option, frequency);
    }

    // Резервное копирование один раз в день
    public double enableBackup(BackupOption b) {
        return enableBackup(b, 1);
    }

    // Резервное копирование с указанием частоты
    public double enableBackup(BackupOption b, int frequency) {
        if (b == null) {
            throw new IllegalArgumentException(
                    "Услуга резервного копирования не указана.");
        }

        if (frequency <= 0) {
            throw new IllegalArgumentException(
                    "Частота копирования должна быть больше нуля.");
        }

        this.appliedOption = b;

        return calculateBillingPrice() + b.getPrice() * frequency;
    }
}