package com.prachi.lld.patterns.structural.decorator.pizza;

public class Farmhouse implements BasePizza{
    @Override
    public String getDescription() {
        return "Farmhouse Pizza";
    }

    @Override
    public double getCost() {
        return 450.00;
    }
}
