import billing.CloudManager;
import model.BackupOption;
import model.UserSubscription;
import model.CorporateSubscription;
import service.impl.SmsNotification;
import service.impl.EmailNotification;

public class Main {

    public static void main(String[] args) {

        BackupOption backup = new BackupOption(
                "Резервное копирование", 100.0);

        // Подписка физического лица
        CloudManager smsManager = new CloudManager(
                new SmsNotification());

        UserSubscription user = new UserSubscription(
                "Личная подписка", 500.0, "512 ГБ");

        int frequency = 3;
        double userPrice = user.calculateFinalPrice(backup, frequency);

        System.out.println("Подписка физического лица:");
        System.out.println("Объём: " + user.getStorageSize());
        System.out.println("Базовая стоимость: " + user.getBasePrice());
        System.out.println("Дополнительная услуга: "
                + user.getAppliedOption().getName());
        System.out.println("Копирований в день: " + frequency);

        smsManager.processPayment(user, "+79123456789", userPrice);

        // Подписка юридического лица
        CloudManager emailManager = new CloudManager(
                new EmailNotification());

        CorporateSubscription corporate = new CorporateSubscription(
                "Корпоративная подписка", 500.0, "2 ТБ", 5);

        double corporatePrice = corporate.calculateBillingPrice();

        System.out.println();
        System.out.println("Подписка юридического лица:");
        System.out.println("Объём: " + corporate.getStorageSize());
        System.out.println("Базовая стоимость: " + corporate.getBasePrice());
        System.out.println("Количество лицензий: "
                + corporate.getActiveLicensesCount());

        emailManager.processPayment(
                corporate, "company@example.com", corporatePrice);

        // Общая статистика
        CloudManager.printGlobalStats();
    }
}