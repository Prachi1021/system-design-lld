package com.prachi.lld.solid.lsp.solution;

public class MotorCycle extends EngineVehicles{
public String getSpecs(){
            return "MotorCycle has "+ this.getNumberOfWheels() + " wheels and engine is started: " + this.startEngine();
    }
}
