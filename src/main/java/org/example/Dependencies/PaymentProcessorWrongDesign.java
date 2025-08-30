package org.example.Dependencies;

public class PaymentProcessorWrongDesign {

    UPIPayment upiPayment; // ❌ tightly coupled

    public PaymentProcessorWrongDesign(UPIPayment upiPayment)
    {
        this.upiPayment=upiPayment;
    }

   public void process()
    {
        upiPayment.pay();
    }
}
