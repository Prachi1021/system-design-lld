package com.prachi.lld.patterns.creational.factory.shape.factorymethod;

import com.prachi.lld.patterns.creational.factory.shape.simplefactory.Shape;
import com.prachi.lld.patterns.creational.factory.shape.simplefactory.ShapeType;

public class FactoryMethodDemo {

    private static Shape getShape(ShapeType shapeType){
        Shape s = null;

        if(shapeType == null){
            return null;
        }

        switch (shapeType){
            case CIRCLE :
                ShapeFactory circle = new CircleFactory();
                s = circle.createShape();
                break;
            case RECTANGLE :
                ShapeFactory rectangle = new RectangleFactory();
                s = rectangle.createShape();
                break;
            case SQUARE :
                ShapeFactory square = new SquareFactory();
                s = square.createShape();
                break;
            default:
                throw new IllegalArgumentException("Shape type not supported");
        }
        return s;
    }


    public static void main(String[] args) {
        ShapeType shapeType = ShapeType.CIRCLE;
        Shape shape = getShape(shapeType);

        shape.computeArea();
        shape.draw();
    }
}
