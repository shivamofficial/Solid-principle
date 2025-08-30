package org.example.SingleResponsibility;

public class CardPayment implements PaymentMethod{
    @Override
    public void pay() {
        System.out.println("Paying via Card");
    }
}
