package com.prachi.lld.patterns.structural.decorator.pizza;

public class PizzaShopDemo {

    public static void main(String[] args) {
        BasePizza pizza = new PlainPizza();
        System.out.println("Description: " + pizza.getDescription() + ", Cost: " + pizza.getCost() + "\n");

        pizza = new ExtraCheeseTopping(pizza);
        System.out.println("Description: " + pizza.getDescription() + ", Cost: " + pizza.getCost() + "\n");

        System.out.println("-------------------------------------------------------------------");


        // Add toppings to the PlainPizza - Extra Cheese Only
        BasePizza pizza2 = new ExtraCheeseTopping(new PlainPizza());
        System.out.println("Order 2: " + pizza2.getDescription() + " = Rs." + pizza2.getCost());
        // Add toppings to the PlainPizza - Extra Cheese and Veggies
         BasePizza pizza3 = new VeggiesTopping(new ExtraCheeseTopping(new TandooriPaneerDelight()));
        System.out.println("Order 3: " + pizza3.getDescription() + " = Rs." + pizza3.getCost());
    }
}
