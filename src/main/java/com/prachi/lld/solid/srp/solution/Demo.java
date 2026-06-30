package com.prachi.lld.solid.srp.solution;

import com.prachi.lld.solid.srp.solution.Marker;

public class Demo {
    public static void main(String[] args){
        Invoice invoice = new Invoice(new Marker("Camlin", "Blue", 10, 2020), 5);
        InvoiceDao invoiceDao = new InvoiceDao(invoice);
        InvoicePrinter invoicePrinter = new InvoicePrinter(invoice);

        invoice.calculateTotalPrice();
        invoiceDao.saveToDB();
        invoicePrinter.printInvoice();
    }
}
