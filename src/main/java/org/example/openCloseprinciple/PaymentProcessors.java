package org.example.openCloseprinciple;

import org.example.SingleResponsibility.PaymentMethod;

public class PaymentProcessors {
    private PaymentMethod paymentMethod;

    public PaymentProcessors(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public void processPayment() {
        paymentMethod.pay();
    }
}
