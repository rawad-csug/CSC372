package Module4;

/** A right circular cone defined by its radius and height. */
public class Cone extends Shape {

    private final double radius;
    private final double height;

    public Cone(double radius, double height) {
        this.radius = requirePositive(radius, "Radius");
        this.height = requirePositive(height, "Height");
    }

    /** Surface area = pi * r * (r + slant height), where slant height = sqrt(r^2 + h^2). */
    @Override
    public double surface_area() {
        return Math.PI * radius * (radius + Math.hypot(radius, height));
    }

    /** Volume = (1/3) * pi * r^2 * h */
    @Override
    public double volume() {
        return Math.PI * radius * radius * height / 3;
    }

    @Override
    public String toString() {
        return String.format("Cone (radius = %.2f, height = %.2f)%n  Surface area: %,.2f%n  Volume: %,.2f",
                radius, height, surface_area(), volume());
    }
}
