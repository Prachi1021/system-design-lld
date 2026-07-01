package com.prachi.lld.solid.lsp.solution;

import java.util.ArrayList;
import java.util.List;

public class Demo {

    public static void main(String[] args) {
        List<Vehicle> vehicles = new ArrayList<>();

        vehicles.add(new MotorCycle());
        vehicles.add(new Bicycle());
        vehicles.add(new Car());

        for(Vehicle vehicle: vehicles){
            System.out.println(vehicle.getNumberOfWheels());
        }
    }
}
