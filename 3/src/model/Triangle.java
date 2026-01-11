package model;

public class Triangle extends Shape {
    private double base;
    private double height;

    public Triangle(String shapeColor, double base, double height) {
        super(shapeColor);
        this.base = base;
        this.height = height;
    }

    @Override
    public double calculateArea() {
        return 0.5 * base * height;
    }

    @Override
    public void draw() {
        System.out.println("Drawing a " + getShapeColor() + " triangle with base " + base + " and height " + height);
    }

    @Override
    public String toString() {
        return super.toString() + String.format(", Type: Triangle, Area: %.2f", calculateArea());
    }
    
}
