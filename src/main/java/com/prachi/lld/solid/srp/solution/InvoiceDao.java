package com.prachi.lld.solid.srp.solution;

public class InvoiceDao {

    Invoice invoice;

    public InvoiceDao(Invoice invoice) {
        this.invoice = invoice;
    }

    public void saveToDB() {
        // logic to save invoice to database
        System.out.println("Invoice data saved into DB");
    }
}
