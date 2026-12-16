package billing;

import model.CloudStorage;
import service.NotificationService;

public class CloudManager {

    // Общая статистика
    private static int totalOrdersCount = 0;
    private static double totalRevenue = 0.0;

    // Сервис уведомлений
    private final NotificationService notificationService;

    // Внедрение зависимости через конструктор
    public CloudManager(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    // Статические геттеры
    public static int getTotalOrdersCount() {
        return totalOrdersCount;
    }

    public static double getTotalRevenue() {
        return totalRevenue;
    }

    // Обработка оплаты
    public void processPayment(CloudStorage sub, String contact,
                               double finalPrice) {
        if (finalPrice <= 0 || !Double.isFinite(finalPrice)) {
            System.out.println("Предупреждение: некорректная стоимость заказа.");
        } else {
            totalOrdersCount++;
            totalRevenue += finalPrice;

            System.out.println("Подписка оплачена: " + sub.getName());
            System.out.printf("Стоимость: %.2f руб.%n", finalPrice);

            String message = String.format(
                    "Подписка «%s» оплачена. Сумма: %.2f руб.",
                    sub.getName(), finalPrice);

            notificationService.sendNotification(message, contact);
        }
    }

    // Вывод общей статистики
    public static void printGlobalStats() {
        System.out.println();
        System.out.println("Общая статистика:");
        System.out.println("Количество заказов: " + getTotalOrdersCount());
        System.out.printf("Общая выручка: %.2f руб.%n", getTotalRevenue());
    }
}