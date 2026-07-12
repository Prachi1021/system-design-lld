package com.prachi.lld.patterns.behavioral.observer.phnstock;

public class PushNotificationObserver implements StockNotificationObserver{
    private final String userId;
    private final String deviceToken;

    public PushNotificationObserver(String userId, String deviceToken) {
        this.userId = userId;
        this.deviceToken = deviceToken;
    }

    @Override
    public void update() {
        sendPushNotification();
    }

    public void sendPushNotification() {
        System.out.println("Sending push notification to device token " + deviceToken + " for user " + userId);
        System.out.println("Product is back in stock! Check it out now.");
    }

    @Override
    public String getUserId() {
        return userId;
    }

    @Override
    public String getNotificationType() {
        return "Push Notification";
    }
}
