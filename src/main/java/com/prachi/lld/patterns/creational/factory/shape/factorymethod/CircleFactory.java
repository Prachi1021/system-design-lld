package com.prachi.lld.patterns.creational.factory.shape.factorymethod;

import com.prachi.lld.patterns.creational.factory.shape.simplefactory.Circle;
import com.prachi.lld.patterns.creational.factory.shape.simplefactory.Shape;

public class CircleFactory extends ShapeFactory{

    @Override
    public Shape createShape() {
        return new Circle();
    }
}
