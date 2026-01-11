package controller;

import java.util.*;
import model.*;
import view.*;

public class ShapeController {
    private Shape[] shapes;
    private ShapeView view;

    public ShapeController(Shape[] shapes, ShapeView view) {
        this.shapes = shapes;
        this.view = view;
    }

    public void printShapes() {
        view.printShapes(shapes);
    }

    public void printTotalArea() {
        double totalArea = 0;
        for (Shape shape : shapes) {
            totalArea += shape.calculateArea();
        }
        view.printTotalArea(totalArea);
    }

    public void printSpecificArea(String type) {
        double specificArea = 0;
        for (Shape shape : shapes) {
            if (shape.getClass().getSimpleName().equals(type)) {
                specificArea += shape.calculateArea();
            }
        }
        view.printSpecificArea(type, specificArea);
    }

    public void sortShapesByArea() {
        Arrays.sort(shapes, ShapeComparators.byArea());
    }

    public void sortShapesByColor() {
        Arrays.sort(shapes, ShapeComparators.byColor());
    }
}