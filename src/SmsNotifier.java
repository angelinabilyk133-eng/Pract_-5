interface SmsNotifier {
    default void send(String msg) { System.out.println("SMS: " + msg); }
}

interface EmailNotifier {
    default void send(String msg) { System.out.println("Email: " + msg); }
}

class MultiNotifier implements SmsNotifier, EmailNotifier {
    @Override
    public void send(String msg) {
        SmsNotifier.super.send(msg);
        EmailNotifier.super.send(msg);
        System.out.println("Всі повідомлення відправлено.");

    }
}
