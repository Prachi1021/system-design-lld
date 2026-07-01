package com.prachi.lld.solid.lsp.violation;

public class Vehicle {

    public Integer getNumberOfWheels() {
        return 2; // Default implementation for a generic vehicle
    }

    public Boolean startEngine() {
        System.out.println("Starting the vehicle's engine");
        return true;
    }
}
