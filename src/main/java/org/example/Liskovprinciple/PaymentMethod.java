package org.example.Liskovprinciple;

public interface
PaymentMethod {
    void pay();


    // issue in cash on delivery-suppose cod implement this method then violation bcz it behave different so solution
    // is use different interface for cod
//    public void pay() {
//        throw new UnsupportedOperationException("Cash on Delivery cannot be auto-processed");
//    }
//}

}