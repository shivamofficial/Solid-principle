package org.example.Dependencies;

public class UpiPayments implements Payment {

    @Override
    public void pay() {
        System.out.println("paid via UPI");
    }
}
