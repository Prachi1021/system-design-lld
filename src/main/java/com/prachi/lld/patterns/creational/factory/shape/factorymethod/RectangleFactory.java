package com.prachi.lld.patterns.creational.factory.shape.factorymethod;

import com.prachi.lld.patterns.creational.factory.shape.simplefactory.Rectangle;
import com.prachi.lld.patterns.creational.factory.shape.simplefactory.Shape;

public class RectangleFactory extends ShapeFactory{
    @Override
    public Shape createShape() {
        return new Rectangle();
    }
}
