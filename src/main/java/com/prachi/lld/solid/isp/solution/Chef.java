package com.prachi.lld.solid.isp.solution;

public class Chef implements ChefTasks{

    @Override
    public void cookFood() {
        System.out.println("Chef is cooking food");
    }

    @Override
    public void cleanKitchen() {
        System.out.println("Chef is cleaning kitchen");
    }

    @Override
    public void prepareIngredients() {
        System.out.println("Chef is preparing ingredients");
    }
}
