class PaymentProcessor {
    public void process(PaymentMethod method, int amount) {
        System.out.println("Процес оплати через " + method.name());
        method.pay(amount);
    }
}
