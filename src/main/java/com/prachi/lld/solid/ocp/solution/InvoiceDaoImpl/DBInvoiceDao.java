package com.prachi.lld.solid.ocp.solution.InvoiceDaoImpl;

import com.prachi.lld.solid.ocp.solution.InvoiceDao;
import com.prachi.lld.solid.srp.solution.Invoice;

public class DBInvoiceDao implements InvoiceDao {
    @Override
    public void saveInvoice(Invoice invoice) {
       // Code to save the invoice to the database
        System.out.println("Saving invoice to the database");
    }
}
