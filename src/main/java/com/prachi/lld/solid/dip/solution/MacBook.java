package com.prachi.lld.solid.dip.solution;

import com.prachi.lld.solid.dip.violation.Keyboard;
import com.prachi.lld.solid.dip.violation.Mouse;

// This is the high-level module that depends on abstractions (Keyboard and Mouse interfaces)
// rather than concrete implementations.
public class MacBook {
    private final Keyboard keyboard;
    private final Mouse mouse;

    //works with any kind of keyboard and mouse that implement the respective interfaces
    public MacBook(Keyboard keyboard, Mouse mouse) {
        this.keyboard = keyboard;
        this.mouse = mouse;
    }

    public Keyboard getKeyboard() {
        return keyboard;
    }

    public Mouse getMouse() {
        return mouse;
    }
}
