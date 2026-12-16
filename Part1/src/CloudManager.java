public class CloudManager {

    // Статические поля для общей статистики
    private static int totalOrdersCount = 0;
    private static double totalRevenue = 0.0;

    // Статические геттеры
    public static int getTotalOrdersCount() {
        return totalOrdersCount;
    }

    public static double getTotalRevenue() {
        return totalRevenue;
    }

    // Регистрация оплаченного заказа
    public static void registerOrder(double price) {
        if (price < 0 || !Double.isFinite(price)) {
            throw new IllegalArgumentException("Некорректная стоимость заказа.");
        }

        totalOrdersCount++;
        totalRevenue += price;
    }

    // Вывод общей статистики
    public static void printGlobalStats() {
        System.out.println();
        System.out.println("Общая статистика:");
        System.out.println("Количество заказов: " + getTotalOrdersCount());
        System.out.printf("Общая выручка: %.2f руб.%n", getTotalRevenue());
    }

    public static void main(String[] args) {

        // Создание дополнительной услуги
        BackupOption backup = new BackupOption("Резервное копирование", 100.0);

        // Создание трёх объектов с использованием разных конструкторов
        CloudStorage storage1 = new CloudStorage("Подписка 1", 500.0);
        CloudStorage storage2 = new CloudStorage("Подписка 2", 500.0, "512 ГБ");
        CloudStorage storage3 = new CloudStorage("Подписка 3", 500.0, "2 ТБ");

        // Первый заказ — без резервного копирования
        double price1 = storage1.calculateFinalPrice();

        System.out.println(storage1.getName());
        System.out.println("Объём: " + storage1.getStorageSize());
        System.out.println("Резервное копирование: не подключено");
        System.out.printf("Итоговая стоимость: %.2f руб.%n", price1);

        registerOrder(price1);

        // Второй заказ — резервное копирование один раз в день
        double price2 = storage2.calculateFinalPrice(backup);

        System.out.println();
        System.out.println(storage2.getName());
        System.out.println("Объём: " + storage2.getStorageSize());
        System.out.println("Дополнительная услуга: "
                + storage2.getAppliedOption().getName());
        System.out.println("Копирований в день: 1");
        System.out.printf("Итоговая стоимость: %.2f руб.%n", price2);

        registerOrder(price2);

        // Третий заказ — резервное копирование три раза в день
        int frequency = 3;
        double price3 = storage3.calculateFinalPrice(backup, frequency);

        System.out.println();
        System.out.println(storage3.getName());
        System.out.println("Объём: " + storage3.getStorageSize());
        System.out.println("Дополнительная услуга: "
                + storage3.getAppliedOption().getName());
        System.out.println("Копирований в день: " + frequency);
        System.out.printf("Итоговая стоимость: %.2f руб.%n", price3);

        registerOrder(price3);

        // Вывод итоговой статистики
        printGlobalStats();
    }
}