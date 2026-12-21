package org.example.model;

public class Payment {

    private int paymentId;
    private double amount;
    private String paymentStatus;

    public Payment(int paymentId, double amount, String paymentStatus) {
        this.paymentId = paymentId;
        this.amount = amount;
        this.paymentStatus = paymentStatus;
    }

    public int getPaymentId() {
        return paymentId;
    }

    public double getAmount() {
        return amount;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }
}
