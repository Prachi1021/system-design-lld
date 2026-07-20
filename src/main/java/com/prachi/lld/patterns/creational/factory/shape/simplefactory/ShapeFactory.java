package com.prachi.lld.patterns.creational.factory.shape.simplefactory;

public class ShapeFactory {

    public static Shape createShapeInstance(ShapeType shapeType) {

        if (shapeType == null) {
            return null;
        }
        //Every new shape changes the same class. everytime we add a new shape, we have to modify this class.
        // This is not a good design.This violates the Open/Closed Principle
        //Instead of one giant factory,Create one factory per object.
        return switch (shapeType) {
            case CIRCLE -> new Circle();
            case RECTANGLE -> new Rectangle();
            case SQUARE -> new Square();
            default -> throw new IllegalArgumentException("Shape type not supported");
        };
    }
}
