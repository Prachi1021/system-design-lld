package com.prachi.lld.patterns.creational.factory.shape.simplefactory;

public class SimpleFactoryDemo {
    public static void main(String[] args) {

        //set the type you want
        ShapeType shapeType = ShapeType.CIRCLE;

        //get the shape
        Shape shape = ShapeFactory.createShapeInstance(shapeType);
        shape.computeArea();



    }
}
