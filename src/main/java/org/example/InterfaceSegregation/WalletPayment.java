package org.example.InterfaceSegregation;

public class WalletPayment implements PaymentService,Splittable{
    @Override
    public void pay() {

    }

    @Override
    public void refund() {

    }

    @Override
    public void emi() {

    }

    @Override
    public void splitPayment() {

    }
}
