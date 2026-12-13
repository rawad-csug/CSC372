package Module4;

/** A sphere defined by its radius. */
public class Sphere extends Shape {

    private final double radius;

    public Sphere(double radius) {
        this.radius = requirePositive(radius, "Radius");
    }

    /** Surface area = 4 * pi * r^2 */
    @Override
    public double surface_area() {
        return 4 * Math.PI * radius * radius;
    }

    /** Volume = (4/3) * pi * r^3 */
    @Override
    public double volume() {
        return 4.0 / 3.0 * Math.PI * Math.pow(radius, 3);
    }

    @Override
    public String toString() {
        return String.format("Sphere (radius = %.2f)%n  Surface area: %,.2f%n  Volume: %,.2f",
                radius, surface_area(), volume());
    }
}
