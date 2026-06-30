package com.prachi.lld.solid.srp.solution;


public class Invoice {
    private Marker marker;
    private int quantity;

    private int total;

    public Invoice(Marker marker, int quantity) {
        this.marker = marker;
        this.quantity = quantity;
    }

    //Calculates the total price of the invoice
    public int calculateTotalPrice() {
        return this.marker.price * this.quantity;
    }

}
