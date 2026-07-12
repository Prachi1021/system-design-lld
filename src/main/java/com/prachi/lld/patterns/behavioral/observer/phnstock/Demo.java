package com.prachi.lld.patterns.behavioral.observer.phnstock;

public class Demo {
    public static void main(String[] args) {
        StockObservable iphoneStock = new IphoneProductObservable("iPhone 16 Pro","IP345",75000,10);

        StockNotificationObserver ob1 = new PushNotificationObserver("prachi123","deviceToken123");
        StockNotificationObserver ob2 = new PushNotificationObserver("john456","deviceToken456");

        StockNotificationObserver ob3 = new EmailNotificationObserver("payal22","payal@gmail.com");
        StockNotificationObserver ob4 = new EmailNotificationObserver("aadi2","adi@gmail.com");

        iphoneStock.purchase(10);

        boolean nextPurchase = iphoneStock.purchase(1);

        if(!nextPurchase){
            iphoneStock.addObserver(ob1);
            iphoneStock.addObserver(ob2);
            iphoneStock.addObserver(ob3);
            iphoneStock.addObserver(ob4);
        }

        iphoneStock.restock(20);
        iphoneStock.purchase(2);
        iphoneStock.purchase(1);

        iphoneStock.removeObserver(ob1);


    }
}
