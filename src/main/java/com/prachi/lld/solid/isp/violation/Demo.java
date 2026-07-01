package com.prachi.lld.solid.isp.violation;

public class Demo {

    public static void main(String[] args){

        Waiter waiter = new Waiter();
        waiter.takeOrder();
        waiter.serveFood();

        //forced to implement methods which are not relevant to Waiter
        //will throw error
        waiter.cleanKitchen();
        waiter.cookFood();
    }
}
