package com.prachi.lld.patterns.structural.decorator.pizza;

public class MushroomToppings extends ToppingDecorator{

    public MushroomToppings(BasePizza basePizza) {
        super(basePizza);
    }

    @Override
    public String getDescription() {
        return basePizza.getDescription() + ", Mushroom";
    }

    @Override
    public double getCost() {
        return basePizza.getCost() + 40.00;
    }
}
