package TP7_1;

public interface PaymentMethod {
	boolean pay(double amount);
    boolean refund(double amount);
    String getName();
}
