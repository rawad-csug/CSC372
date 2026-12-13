package Module4;

/**
 * Abstract base class for 3D shapes. Every shape must be able to
 * compute its own surface area and volume.
 */
public abstract class Shape {

    /** Returns the total surface area of the shape. */
    public abstract double surface_area();

    /** Returns the volume of the shape. */
    public abstract double volume();

    /**
     * Shared check used by every subclass constructor.
     * Throws an error if a measurement is zero or negative.
     */
    protected static double requirePositive(double value, String name) {
        if (value <= 0) {
            throw new IllegalArgumentException(name + " must be greater than 0 (got " + value + ")");
        }
        return value;
    }
}