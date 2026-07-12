package com.prachi.lld.patterns.behavioral.observer.phnstock;

import java.util.ArrayList;
import java.util.List;

public class IphoneProductObservable implements StockObservable{
    private int stockQuantity;
    private final List<StockNotificationObserver> observers;
    private final String productName;
    private final String productId;
    private final double price;

    public IphoneProductObservable(String productName, String productId, double price, int stockQuantity) {
        this.productName = productName;
        this.productId = productId;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.observers = new ArrayList<>();
    }

    @Override
    public void addObserver(StockNotificationObserver observer) {
        observers.add(observer);
        System.out.println("[+]" + observer.getUserId() + " subscribed for notifications on " + productName);
    }

    @Override
    public void removeObserver(StockNotificationObserver observer) {
        observers.remove(observer);
        System.out.println("[-]" + observer.getUserId() + " unsubscribed for notifications on " + productName);
    }

    @Override
    public void notifyStockObservers() {
        if(stockQuantity>0 && !observers.isEmpty()){
            System.out.println("Notifying "+ observers.size() + "subscribers...");

            // Create a copy to avoid concurrent modification
            List<StockNotificationObserver> observerToNotify = new ArrayList<>(observers);
            for(StockNotificationObserver observer : observerToNotify){
                observer.update();
            }
        }
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public String getProductName() {
        return productName;
    }

    public String getProductId() {
        return productId;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public boolean purchase(int quantity) {
        if(quantity <= stockQuantity) {
            stockQuantity -= quantity;
            System.out.println("Purchase successful. Remaining stock: " + stockQuantity);
            return true;
        } else {
            System.out.println("Purchase failed. Not enough stock available.");
            return false;
        }
    }



    @Override
    public void restock(int quantity) {
        boolean wasOutOfStock = (stockQuantity == 0);
        stockQuantity += quantity;
        System.out.println("Restocked " + quantity + " units. Current stock: " + stockQuantity);

        if(wasOutOfStock && stockQuantity > 0) {
            notifyStockObservers();
        }
    }
}
