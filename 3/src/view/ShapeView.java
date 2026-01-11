package view;

import model.Shape;

public class ShapeView {
    public void printShapes(Shape[] shapes) {
        for (Shape shape : shapes) {
            shape.draw();
            System.out.println(shape.toString());
        }
    }

    public void printTotalArea(double area) {
        System.out.printf("Total area of all figures: %.2f\n", area);
    }

    public void printSpecificArea(String type, double area) {
        System.out.printf("Total area of figures of type '%s': %.2f\n", type, area);
    }
}

