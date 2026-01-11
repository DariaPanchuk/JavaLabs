package model;

public class Rectangle extends Shape {
    private double width;
    private double height;

    public Rectangle(String shapeColor, double width, double height) {
        super(shapeColor);
        this.width = width;
        this.height = height;
    }

    @Override
    public double calculateArea() {
        return width * height;
    }

    @Override
    public void draw() {
        System.out.println("Drawing a " + getShapeColor() + " rectangle with width " + width + " and height " + height);
    }

    @Override
    public String toString() {
        return super.toString() + String.format(", Type: Rectangle, Area: %.2f", calculateArea());
    }
    
}
