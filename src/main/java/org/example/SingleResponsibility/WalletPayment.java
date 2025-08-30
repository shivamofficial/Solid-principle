package org.example.SingleResponsibility;

public class WalletPayment implements PaymentMethod {
    @Override
    public void pay() {
        System.out.println("Paying via Wallet");
    }
}
