package com.prachi.lld.patterns.behavioral.observer.phnstock;

public interface StockObservable {

    void addObserver(StockNotificationObserver observer);
    void removeObserver(StockNotificationObserver observer);
    void notifyStockObservers();
    boolean purchase(int quantity);
    void restock(int quantity);
}
