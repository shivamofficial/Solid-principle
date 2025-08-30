package org.example.Liskovprinciple;

public class Cashpayment implements CollectCash{
    @Override
    public void collect() {
        System.out.println("Cash collected at delivery");
    }
//    @Override
//    public void pay() {
//        throw new UnsupportedOperationException("Cash on Delivery cannot be auto-processed");
//    }
}
