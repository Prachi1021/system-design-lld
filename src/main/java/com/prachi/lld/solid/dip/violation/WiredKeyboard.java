package com.prachi.lld.solid.dip.violation;

// Low-level module - concrete implementation
public class WiredKeyboard implements Keyboard{
    private final String model;
    private final String connectionType;
    private final String layout;

    public WiredKeyboard(String model, String connectionType, String layout) {
        this.model = model;
        this.connectionType = connectionType;
        this.layout = layout;
    }


    @Override
    public void getSpecs() {
        System.out.println("Wired Keyboard Specs:");
        System.out.println("Model: " + model);
        System.out.println("Connection Type: " + connectionType);
        System.out.println("Layout: " + layout);
    }
}
