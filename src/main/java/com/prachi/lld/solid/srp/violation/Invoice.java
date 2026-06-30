package com.prachi.lld.solid.srp.violation;


//Violates SRP by having multiple responsibilities
public class Invoice {
    private Marker marker;
    private int quantity;

    public Invoice(Marker marker, int quantity) {
        this.marker = marker;
        this.quantity = quantity;
    }

    //Calculates the total price of the invoice
    public int calculateTotalPrice() {
        return marker.price * this.quantity;
    }

    //Prints the invoice
    public void printInvoice(){
        //Print the invoice
        System.out.println("Invoice for " + quantity + " " + marker.name + "(s) of color " + marker.color + " for the year " + marker.year + " is: " + calculateTotalPrice());
    }

    //Saves the invoice data into DB
    public void saveToDB(){
        //Save the data into DB
        System.out.println("Invoice data saved into DB");
    }
}
