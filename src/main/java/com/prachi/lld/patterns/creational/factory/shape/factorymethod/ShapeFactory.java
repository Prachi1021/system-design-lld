package com.prachi.lld.patterns.creational.factory.shape.factorymethod;

import com.prachi.lld.patterns.creational.factory.shape.simplefactory.Shape;

//Whoever extends me must know how to create a Shape
//This is not creating objects itself.
//Every factory must implement the createShape method to create a shape
public abstract class ShapeFactory {

        public abstract Shape createShape();
}
