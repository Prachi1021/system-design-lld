package com.prachi.lld.solid.srp.violation;

public class Demo {
    public static void main(String[] args){
        Invoice invoice = new Invoice(new Marker("Camlin", "Blue", 10, 2020), 5);

        invoice.calculateTotalPrice();
        invoice.printInvoice();
        invoice.saveToDB();
    }
}
