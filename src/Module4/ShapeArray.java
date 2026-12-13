package Module4;

import java.util.function.Supplier;

/**
 * Driver class. Builds one sphere, one cylinder and one cone, stores them
 * in shapeArray, and prints each one through its toString method.
 * Extra test cases follow, including invalid input.
 */
public class ShapeArray {

    public static void main(String[] args) {
        // Test case 1: required setup with whole-number sizes
        Sphere sphere = new Sphere(3);
        Cylinder cylinder = new Cylinder(2, 5);
        Cone cone = new Cone(3, 4);

        Shape[] shapeArray = {sphere, cylinder, cone};
        printShapes("Test case 1: Whole-number sizes", shapeArray);

        // Test case 2: decimal sizes
        printShapes("Test case 2: Decimal sizes",
                new Shape[] {new Sphere(1.5), new Cylinder(0.75, 10.25), new Cone(2.5, 6.5)});

        // Test case 3: large sizes
        printShapes("Test case 3: Large sizes",
                new Shape[] {new Sphere(100), new Cylinder(50, 200), new Cone(60, 80)});

        // Test case 4: invalid input should be rejected with a clear message
        System.out.println("=== Test case 4: Invalid input ===");
        tryToCreate("Sphere with radius -2", () -> new Sphere(-2));
        tryToCreate("Cylinder with height 0", () -> new Cylinder(3, 0));
        tryToCreate("Cone with radius 0", () -> new Cone(0, 4));
    }

    /** Loops through the array and prints each shape using its toString method. */
    private static void printShapes(String title, Shape[] shapeArray) {
        System.out.println("=== " + title + " ===");
        for (Shape shape : shapeArray) {
            System.out.println(shape);
        }
        System.out.println();
    }

    /** Tries to build a shape and prints the error message if the input is invalid. */
    private static void tryToCreate(String description, Supplier<Shape> builder) {
        try {
            System.out.println(builder.get());
        } catch (IllegalArgumentException e) {
            System.out.println(description + " -> Error: " + e.getMessage());
        }
    }
}