package TP7_1;

public class PayPal implements PaymentMethod {
    private String email;
    private double balance;

    public PayPal(String email, double balance) {
        this.email = email;
        this.balance = balance;
    }

    @Override
    public boolean pay(double amount) {
        if (amount <= balance) { balance -= amount; return true; }
        return false;
    }

    @Override
    public boolean refund(double amount) { balance += amount; return true; }

    @Override
    public String getName() { return "PayPal[" + email + "]"; }
}
