package model;

import java.util.*;

public class ShapeComparators {
    public static Comparator<Shape> byArea() {
        return new Comparator<Shape>() {
            @Override
            public int compare(Shape figure1, Shape figure2) {
                return Double.compare(figure1.calculateArea(), figure2.calculateArea());
            }
        };
    }

    public static Comparator<Shape> byColor() {
        return new Comparator<Shape>() {
            @Override
            public int compare(Shape figure1, Shape figure2) {
                return figure1.getShapeColor().compareTo(figure2.getShapeColor());
            }
        };
    }
}
