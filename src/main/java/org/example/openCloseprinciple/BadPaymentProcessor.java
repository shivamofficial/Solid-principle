package org.example.openCloseprinciple;

public class BadPaymentProcessor {

    public void paymentprocess(String type)
    {

        if (type.equals("UPI")) {
            System.out.println("Paying via UPI");
        } else if (type.equals("Wallet")) {
            System.out.println("Paying via Wallet");
        } else if (type.equals("Card")) {
            System.out.println("Paying via Card");
        }
        // Tomorrow: if we add Crypto → need to modify again
    }
}
