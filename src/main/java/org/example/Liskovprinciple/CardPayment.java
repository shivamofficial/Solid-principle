package org.example.Liskovprinciple;

public class CardPayment implements PaymentMethod{
    @Override
    public void pay() {
        System.out.println("Paid via card");
    }
}
