package com.prachi.lld.patterns.structural.decorator.pizza;

public class ExtraCheeseTopping extends ToppingDecorator{

    public ExtraCheeseTopping(BasePizza basePizza) {
        super(basePizza);
    }


    @Override
    public String getDescription() {
        return basePizza.getDescription() + " + Extra Cheese";
    }

    @Override
    public double getCost() {
        return basePizza.getCost() + 50.00;
    }
}
