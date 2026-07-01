package com.prachi.lld.solid.isp.solution;

public class Waiter implements WaiterTasks{
    @Override
    public void takeOrder() {
        System.out.println("Waiter is taking order");
    }

    @Override
    public void serveFood() {
        System.out.println("Waiter is serving food");
    }
}
