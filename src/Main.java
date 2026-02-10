public class Main {
    public static void main(String[] args) {

        System.out.println("Завдання 1");
        PaymentMethod card = new CardPayment();
        PaymentMethod payPal = new PayPalPayment();
        PaymentProcessor processor = new PaymentProcessor();
        processor.process(card, 100);
        processor.process(payPal, 250);
        System.out.println("Test Default Method:");
        card.payWithFee(500, 15);


        System.out.println("Завдання 2");
        ReportGenerator dailyReport = new DailyReport();
        dailyReport.generate();


        System.out.println("Завдання 3");
        MultiNotifier notifier = new MultiNotifier();
        notifier.send("Увага! Це тестове повідомлення.");
    }
}