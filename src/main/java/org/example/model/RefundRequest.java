
package org.example.model;

public class RefundRequest {

    private int paymentId;
    private double refundAmount;
    private String reason;

    public RefundRequest(int paymentId, double refundAmount, String reason) {
        this.paymentId = paymentId;
        this.refundAmount = refundAmount;
        this.reason = reason;
    }

    public int getPaymentId() {
        return paymentId;
    }

    public double getRefundAmount() {
        return refundAmount;
    }

    public String getReason() {
        return reason;
    }
}
