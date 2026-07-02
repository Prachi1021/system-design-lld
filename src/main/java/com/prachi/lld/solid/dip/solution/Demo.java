package com.prachi.lld.solid.dip.solution;

import com.prachi.lld.solid.dip.violation.BluetoothKeyboard;
import com.prachi.lld.solid.dip.violation.BluetoothMouse;
import com.prachi.lld.solid.dip.violation.WiredKeyboard;
import com.prachi.lld.solid.dip.violation.WiredMouse;

public class Demo {

    public static void main(String[] args){
        // Can easily create macbooks with different combinations of keyboard and mouse
        WiredKeyboard wiredKeyboard = new WiredKeyboard("FS01","Dell","Upper");
        WiredMouse wiredMouse = new WiredMouse("MS01","Dell",2);

        MacBook macBook = new MacBook(wiredKeyboard, wiredMouse);
        macBook.getKeyboard().getSpecs();
        macBook.getMouse().getSpecs();

        System.out.println("---------------------------");

        BluetoothKeyboard bluetoothKeyboard = new BluetoothKeyboard("BT01","Logitech","Upper");
        BluetoothMouse bluetoothMouse = new BluetoothMouse("BTMS01","Logitech",3);

        MacBook  macBook2 = new MacBook(bluetoothKeyboard, bluetoothMouse);
        macBook2.getKeyboard().getSpecs();
        macBook2.getMouse().getSpecs();
    }
}
