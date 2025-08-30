package org.example.SingleResponsibility;

public class PaymentProcessor  {


    PaymentMethod paymentMethod;


    public PaymentProcessor(PaymentMethod paymentMethod)
    {
        this.paymentMethod=paymentMethod;
    }

    public void processPayment()
    {
        paymentMethod.pay();
    }
}
