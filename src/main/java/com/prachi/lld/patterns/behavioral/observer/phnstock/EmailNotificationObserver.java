package com.prachi.lld.patterns.behavioral.observer.phnstock;

public class EmailNotificationObserver implements StockNotificationObserver{

    private final String userId;
    private final String emailAddress;

    public EmailNotificationObserver(String userId, String emailAddress) {
        this.userId = userId;
        this.emailAddress = emailAddress;
    }

    @Override
    public void update() {
        sendEmail();
    }

    public void sendEmail() {
        System.out.println("Sending email notification to " + emailAddress + " for user " + userId);
        System.out.println("Product is back in stock! Check it out now.");
    }

    @Override
    public String getUserId() {
        return userId;
    }

    @Override
    public String getNotificationType() {
        return "Email Notification";
    }
}
