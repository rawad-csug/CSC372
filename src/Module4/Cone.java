package Module4;

public class Cone extends Shape {

    private final double radius;
    private final double height;

    public Cone(double radius, double height) {
        this.radius = requirePositive(radius, "Radius");
        this.height = requirePositive(height, "Height");
    }

    @Override
    public double surface_area() {
        return Math.PI * radius * (radius + Math.hypot(radius, height));
    }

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
