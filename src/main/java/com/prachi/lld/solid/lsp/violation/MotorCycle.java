package com.prachi.lld.solid.lsp.violation;

public class MotorCycle extends Vehicle{

    public String getSpecs(){
            return "MotorCycle has "+ this.getNumberOfWheels() + " wheels and engine is started: " + this.startEngine();
    }
}
