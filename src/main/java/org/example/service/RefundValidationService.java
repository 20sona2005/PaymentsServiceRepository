
package org.example.service;

public class RefundValidationService {

    public boolean validateRefund(double paymentAmount, double refundAmount) {

        if (paymentAmount <= 0 || refundAmount <= 0) {
            return false;
        }

        if (refundAmount > paymentAmount) {
            return false;
        }

        return true;
    }
}

