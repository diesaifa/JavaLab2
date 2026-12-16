public class CloudStorage {

    private final String name;
    private double basePrice;
    private String storageSize;
    private BackupOption appliedOption = null;

    // Основной конструктор
    public CloudStorage(String name, double basePrice, String storageSize) {
        this.name = name;
        setBasePrice(basePrice);
        setStorageSize(storageSize);
    }

    // Дополнительный конструктор
    public CloudStorage(String name, double basePrice) {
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

    // Сеттер базовой стоимости
    public void setBasePrice(double basePrice) {
        if (basePrice < 0 || !Double.isFinite(basePrice)) {
            throw new IllegalArgumentException("Некорректная стоимость.");
        }

        this.basePrice = basePrice;
    }

    // Сеттер объёма хранилища
    public void setStorageSize(String storageSize) {
        if (!"100 ГБ".equals(storageSize)
                && !"512 ГБ".equals(storageSize)
                && !"2 ТБ".equals(storageSize)) {
            throw new IllegalArgumentException("Недопустимый объём хранилища.");
        }

        this.storageSize = storageSize;
    }

    // Расчёт стоимости без дополнительной услуги
    public double calculateFinalPrice() {
        double coefficient = switch (storageSize) {
            case "100 ГБ" -> 1.0;
            case "512 ГБ" -> 2.0;
            case "2 ТБ" -> 4.0;
            default -> throw new IllegalArgumentException("Неизвестный тариф.");
        };

        return basePrice * coefficient;
    }

    // Расчёт стоимости с резервным копированием
    public double calculateFinalPrice(BackupOption option) {
        return enableBackup(option);
    }

    // Расчёт стоимости с учётом частоты копирования
    public double calculateFinalPrice(BackupOption option, int frequency) {
        return enableBackup(option, frequency);
    }

    // Подключение резервного копирования один раз в день
    public double enableBackup(BackupOption b) {
        return enableBackup(b, 1);
    }

    // Подключение резервного копирования несколько раз в день
    public double enableBackup(BackupOption b, int frequency) {
        if (b == null) {
            throw new IllegalArgumentException("Услуга резервного копирования не указана.");
        }

        if (frequency <= 0) {
            throw new IllegalArgumentException("Частота копирования должна быть больше нуля.");
        }

        this.appliedOption = b;

        return calculateFinalPrice() + b.getPrice() * frequency;
    }
}