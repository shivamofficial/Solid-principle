package org.example.SingleResponsibility;

public class UPIPayment implements PaymentMethod{
    @Override
    public void pay() {
        System.out.println("Paying via UPI");
    }
}
