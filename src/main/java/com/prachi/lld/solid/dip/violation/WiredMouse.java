package com.prachi.lld.solid.dip.violation;

public class WiredMouse implements Mouse{
    private final String model;
    private final String connectionType;
    private final int dpi;

    public WiredMouse(String model, String connectionType, int dpi) {
        this.model = model;
        this.connectionType = connectionType;
        this.dpi = dpi;
    }

    @Override
    public void getSpecs() {
        System.out.println("Wired Mouse Specs:");
        System.out.println("Model: " + model);
        System.out.println("Connection Type: " + connectionType);
        System.out.println("DPI: " + dpi);
    }
}
