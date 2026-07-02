package com.prachi.lld.solid.dip.violation;

public class Demo {
    public static void main(String[] args) {

        // create keyboard and mouse objects
        WiredKeyboard wiredKeyboard = new WiredKeyboard("USB", "Dell", "F602");
        WiredMouse wiredMouse = new WiredMouse("USB", "Dell", 1600);

        // create macbook
        MacBook macBookWithWiredParts = new MacBook(wiredKeyboard, wiredMouse);
        macBookWithWiredParts.getKeyboard().getSpecs();
        macBookWithWiredParts.getMouse().getSpecs();

        // create macbook with bluetooth keyboard and mouse
        // MacBook macBookWithBluetoothParts = newMacBook(bluetoothKeyboard, bluetoothKeyboard);
        // cannot create macbook with bluetooth keyboard and mouse because
        // macbook depends on wired keyboard and mouse - tight coupling - violation of DIP
    }
}