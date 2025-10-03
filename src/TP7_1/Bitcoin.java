package TP7_1;

public class Bitcoin implements PaymentMethod {
    private String wallet;
    private double balance;

    public Bitcoin(String wallet, double balance) { this.wallet = wallet; this.balance = balance; }

    @Override
    public boolean pay(double amount) {
        if (amount <= balance) { balance -= amount; return true; }
        return false;
    }

    @Override
    public boolean refund(double amount) { balance += amount; return true; }

    @Override
    public String getName() { return "Bitcoin[" + wallet + "]"; }
}
