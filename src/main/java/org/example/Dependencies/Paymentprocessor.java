package org.example.Dependencies;

public class Paymentprocessor {

    Payment payment;

    public Paymentprocessor(Payment payment)
    {
        this.payment=payment;
    }

    void process()
    {
        payment.pay();
    }
}
