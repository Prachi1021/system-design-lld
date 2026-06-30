package com.prachi.lld.solid.srp.solution;

public class InvoicePrinter {

    private Invoice invoice;

    public InvoicePrinter(Invoice invoice) {
        this.invoice = invoice;
    }

    public void printInvoice() {
        // logic to print invoice
        System.out.println("Invoice printed: "+ "Total price: " + invoice.calculateTotalPrice());
    }
}
