
package org.example.service;

import org.example.exception.RefundException;
import org.example.model.RefundRequest;

public class RefundService {

    private RefundValidationService validator = new RefundValidationService();

    public String processRefund(RefundRequest request) throws RefundException {

        if (!validator.validateRefund(10000, request.getRefundAmount())) {
            throw new RefundException("Invalid refund amount");
        }

        return "Refund processed successfully";
    }
}

