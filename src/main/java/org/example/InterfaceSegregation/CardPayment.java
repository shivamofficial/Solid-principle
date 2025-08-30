package org.example.InterfaceSegregation;

public class CardPayment implements PaymentService,Refundable{
    @Override
    public void pay() {

    }

    @Override
    public void refund() {

    }

    @Override
    public void emi() {

    }
}
