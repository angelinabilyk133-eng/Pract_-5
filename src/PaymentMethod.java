interface PaymentMethod {
    String name();
    void pay(int amount);

    default void payWithFee(int amount, int fee) {
        System.out.println("Комісія: " + fee);
        pay(amount + fee);
    }
}
