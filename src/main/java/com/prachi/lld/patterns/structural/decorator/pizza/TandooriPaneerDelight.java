package com.prachi.lld.patterns.structural.decorator.pizza;

public class TandooriPaneerDelight implements BasePizza{
    @Override
    public String getDescription() {
        return "Tandoori Paneer Delight Pizza";
    }

    @Override
    public double getCost() {
        return 500.00;
    }
}
