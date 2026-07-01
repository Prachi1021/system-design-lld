package com.prachi.lld.solid.ocp.violation;

import com.prachi.lld.solid.srp.solution.Invoice;

//Tested and live
//Want to add method of sa invoice to file
public class InvoiceDao {

    Invoice invoice;

    public InvoiceDao(Invoice invoice) {
       this.invoice = invoice;
    }

    //Implemented method
    public void saveInvoiceToDB(Invoice invoice) {
        // Code to save the invoice to the database
        System.out.println("Saving invoice to the database");
    }

    //Changing the tested code which violates open for modification principle
    // Every time we add a new save function, we need to modify the existing InvoiceDao class
    public void saveInvoiceToFile(Invoice invoice) {
        // Code to save the invoice to a file
        System.out.println("Saving invoice to a file");
    }
}
