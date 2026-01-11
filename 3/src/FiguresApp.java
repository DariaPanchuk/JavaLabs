import java.util.*;
import model.*;
import view.*;
import controller.*;

public class FiguresApp {
    public static void main(String[] args) {
        ShapeView view = new ShapeView();
        Shape[] shapes = generateShapes(10);
        ShapeController controller = new ShapeController(shapes, view);

        System.out.println("\n--- Figures: ---");
        controller.printShapes();
        controller.printTotalArea();

        System.out.println("\n--- Areas by type: ---");
        controller.printSpecificArea("Rectangle");
        controller.printSpecificArea("Triangle");
        controller.printSpecificArea("Circle");

        System.out.println("\n--- Shapes sorted by area: ---");
        controller.sortShapesByArea();
        controller.printShapes();

        System.out.println("\n--- Shapes sorted by color: ---");
        controller.sortShapesByColor();
        controller.printShapes();
    }

    private static Shape[] generateShapes(int count) {
        Shape[] shapes = new Shape[count];
        Random rand = new Random();
        String[] colors = { "Red", "Blue", "Green", "Yellow", "Black", "White", "Purple", "Orange", "Pink", "Gray" };

        for (int i = 0; i < count; i++) {
            String color = colors[rand.nextInt(colors.length)];
            int type = rand.nextInt(3);

            switch (type) {
                case 0 -> shapes[i] = new Rectangle(color, 1 + rand.nextInt(10), 1 + rand.nextInt(10));
                case 1 -> shapes[i] = new Circle(color, 1 + rand.nextInt(10));
                case 2 -> shapes[i] = new Triangle(color, 2 + rand.nextInt(10), 2 + rand.nextInt(10));
            }
        }
        return shapes;
    }
}
