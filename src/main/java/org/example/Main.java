package org.example;

import org.example.SingleResponsibility.CardPayment;
import org.example.SingleResponsibility.PaymentProcessor;
import org.example.SingleResponsibility.UPIPayment;
import org.example.SingleResponsibility.WalletPayment;

public class Main {
    public static void main(String[] args) {


        //System.out.println("Hello world!");

        UPIPayment upi = new UPIPayment();
        WalletPayment wallet= new WalletPayment();
        CardPayment card=new CardPayment();


        PaymentProcessor processor1=new PaymentProcessor(upi);
        processor1.processPayment();


        PaymentProcessor processor2=new PaymentProcessor(wallet);
        processor2.processPayment();



    }
}