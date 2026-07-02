package com.prachi.lld.solid.dip.violation;

// VIOLATION OF DIP
// High-level module directly depending on low-level module
public class MacBook {
    private final WiredKeyboard wiredKeyboard;
    private final WiredMouse wiredMouse;

    // Direct dependency on concrete class
    public MacBook(WiredKeyboard wiredKeyboard, WiredMouse wiredMouse) {
        //Tight Coupling
        this.wiredKeyboard = wiredKeyboard;
        this.wiredMouse = wiredMouse;
    }

    public Mouse getMouse() {
        return wiredMouse;
    }

    public Keyboard getKeyboard() {
        return wiredKeyboard;
    }
}
