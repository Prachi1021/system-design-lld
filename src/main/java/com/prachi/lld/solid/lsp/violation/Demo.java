package com.prachi.lld.solid.lsp.violation;

import java.util.ArrayList;
import java.util.List;

public class Demo {
    public static void main(String[] args) {
        List<Vehicle> vehicles = new ArrayList<>();
        vehicles.add(new MotorCycle());
        vehicles.add(new Bicycle());

        for(Vehicle vehicle: vehicles){
            System.out.println(vehicle.startEngine().toString());
        }
    }
}
