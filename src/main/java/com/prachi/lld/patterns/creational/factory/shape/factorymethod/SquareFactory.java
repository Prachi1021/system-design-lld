package com.prachi.lld.patterns.creational.factory.shape.factorymethod;

import com.prachi.lld.patterns.creational.factory.shape.simplefactory.Shape;
import com.prachi.lld.patterns.creational.factory.shape.simplefactory.Square;

public class SquareFactory extends ShapeFactory{
    @Override
    public Shape createShape() {
        return new Square();
    }
}
