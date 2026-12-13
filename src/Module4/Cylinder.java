package Module4;

/** A cylinder defined by its radius and height. */
public class Cylinder extends Shape {

    private final double radius;
    private final double height;

    public Cylinder(double radius, double height) {
        this.radius = requirePositive(radius, "Radius");
        this.height = requirePositive(height, "Height");
    }

    /** Surface area = 2 * pi * r * (r + h), which covers both bases and the side. */
    @Override
    public double surface_area() {
        return 2 * Math.PI * radius * (radius + height);
    }

    /** Volume = pi * r^2 * h */
    @Override
    public double volume() {
        return Math.PI * radius * radius * height;
    }

    @Override
    public String toString() {
        return String.format("Cylinder (radius = %.2f, height = %.2f)%n  Surface area: %,.2f%n  Volume: %,.2f",
                radius, height, surface_area(), volume());
    }
}
