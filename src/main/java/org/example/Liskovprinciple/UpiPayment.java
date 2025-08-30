package org.example.Liskovprinciple;

public class UpiPayment implements PaymentMethod{
    @Override
    public void pay() {
        System.out.println("Paid via UPI");
    }
}
