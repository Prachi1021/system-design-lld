package com.prachi.lld.solid.ocp.solution;

import com.prachi.lld.solid.ocp.solution.InvoiceDaoImpl.DBInvoiceDao;
import com.prachi.lld.solid.ocp.solution.InvoiceDaoImpl.FileInvoiceDao;
import com.prachi.lld.solid.srp.solution.Invoice;
import com.prachi.lld.solid.srp.solution.Marker;

public class Demo {
    public static void main(String[] args) {
        Invoice invoice = new Invoice(new Marker("name", "color", 10,
                2020), 10);

        InvoiceDao dbInvoiceDao = new DBInvoiceDao();
        dbInvoiceDao.saveInvoice(invoice);

        InvoiceDao fileInvoiceDao = new FileInvoiceDao();
        fileInvoiceDao.saveInvoice(invoice);

        // The system is:
        // - OPEN for extension (new save functions can be added)
        // - CLOSED for modification (existing code remains unchanged)
        }
}
