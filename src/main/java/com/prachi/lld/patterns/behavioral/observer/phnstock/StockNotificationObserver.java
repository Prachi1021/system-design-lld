package com.prachi.lld.patterns.behavioral.observer.phnstock;

public interface StockNotificationObserver {
    void update();
    String getUserId();
    String getNotificationType();
}
