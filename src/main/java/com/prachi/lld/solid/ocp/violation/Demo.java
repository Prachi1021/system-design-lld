package com.prachi.lld.solid.ocp.violation;

import com.prachi.lld.solid.srp.solution.Invoice;
import com.prachi.lld.solid.srp.solution.Marker;

public class Demo {

    public static void main(String[] args) {
        Invoice invoice = new Invoice(new Marker("Camlin", "Blue", 10,2020),4);
        InvoiceDao invoiceDao = new InvoiceDao(invoice);

        // Save the invoice to the database
        invoiceDao.saveInvoiceToDB(invoice);

        // Save the invoice to a file
        invoiceDao.saveInvoiceToFile(invoice);


        // Problem: If we want to add a new function like saveToMongoDB()
        // we need to modify InvoiceDao and all its derived classes(ifexists)
        // This violates the "closed for modification" part of OCP
    }
}
