package org.example.InterfaceSegregation;

public interface PaymentService {

    void pay();
    void refund();
    void emi();

    // suppose this(emi) is not supported by crypto and upi payment
    // but this interface is also used by upi and crypto so it forcefully try to implement in implementation class
    // which is not good practise

    // so create differenet interface for it


//    interface Payment {
//        void pay();
//    }
//
//    interface Refundable {
//        void refund();
//    }
//
//    interface Cashbackable {
//        void cashback();
//    }
//
//    interface Splittable {
//        void splitPayment();
//    }
//    interface emi()
//{
//
//}





}
