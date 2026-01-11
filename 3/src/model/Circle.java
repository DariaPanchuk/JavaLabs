package model;

public class Circle extends Shape {
    private double radius;

    public Circle(String shapeColor, double radius) {
        super(shapeColor);
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public void draw() {
        System.out.println("Drawing a " + getShapeColor() + " circle with radius " + radius);
    }

    @Override
    public String toString() {
        return super.toString() + String.format(", Type: Circle, Area: %.2f", calculateArea());
    }
}