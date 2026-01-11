package model;

public abstract class Shape implements Drawable{
    private String shapeColor;

    public Shape(String shapeColor) {
        this.shapeColor = shapeColor;
    }

    public String getShapeColor() {
        return shapeColor;
    }

    public abstract double calculateArea();

    @Override
    public abstract void draw();

    @Override
    public String toString() {
        return "Color: " + shapeColor;
    }
}