// Enum for Units
enum Unit {
    FEET, INCHES
}

// Generic Quantity Length class
class QuantityLength {

    private double value;
    private Unit unit;

    // Conversion factors (to FEET as base unit)
    private static final double INCH_TO_FEET = 1.0 / 12.0;

    public QuantityLength(double value, Unit unit) {
        this.value = value;
        this.unit = unit;
    }

    // Convert everything to FEET
    private double toFeet() {
        switch (unit) {
            case FEET:
                return value;
            case INCHES:
                return value * INCH_TO_FEET;
            default:
                throw new IllegalArgumentException("Unsupported unit");
        }
    }

    // Equality check
    public boolean isEqual(QuantityLength other) {
        if (other == null) return false;

        double thisValue = this.toFeet();
        double otherValue = other.toFeet();

        return Double.compare(thisValue, otherValue) == 0;
    }
}

// Main App
public class QuantityMeasurementAppUC3 {

    public static void main(String[] args) {

        // Example 1: Same unit
        QuantityLength q1 = new QuantityLength(10.0, Unit.FEET);
        QuantityLength q2 = new QuantityLength(10.0, Unit.FEET);

        System.out.println("Feet vs Feet: " + q1.isEqual(q2));

        // Example 2: Different units (conversion)
        QuantityLength q3 = new QuantityLength(1.0, Unit.FEET);
        QuantityLength q4 = new QuantityLength(12.0, Unit.INCHES);

        System.out.println("Feet vs Inches: " + q3.isEqual(q4));

        // Example 3: Not equal
        QuantityLength q5 = new QuantityLength(2.0, Unit.FEET);
        QuantityLength q6 = new QuantityLength(12.0, Unit.INCHES);

        System.out.println("Not Equal Case: " + q5.isEqual(q6));

        System.out.println("Program continues...");
    }
}