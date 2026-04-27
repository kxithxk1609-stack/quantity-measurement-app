// Feet class
class Feet {
    private double value;

    public Feet(double value) {
        this.value = value;
    }

    public boolean isEqual(Feet other) {
        if (other == null) return false;
        return Double.compare(this.value, other.value) == 0;
    }
}

// Inches class
class Inches {
    private double value;

    public Inches(double value) {
        this.value = value;
    }

    public boolean isEqual(Inches other) {
        if (other == null) return false;
        return Double.compare(this.value, other.value) == 0;
    }
}

// Main Application
public class QuantityMeasurementAppUC2 {

    // Static method for Feet comparison
    public static boolean compareFeet(double a, double b) {
        Feet f1 = new Feet(a);
        Feet f2 = new Feet(b);
        return f1.isEqual(f2);
    }

    // Static method for Inches comparison
    public static boolean compareInches(double a, double b) {
        Inches i1 = new Inches(a);
        Inches i2 = new Inches(b);
        return i1.isEqual(i2);
    }

    public static void main(String[] args) {

        // Hard-coded values (as per UC2)
        double feet1 = 10.0;
        double feet2 = 10.0;

        double inch1 = 12.0;
        double inch2 = 12.0;

        // Compare Feet
        boolean feetResult = compareFeet(feet1, feet2);
        System.out.println("Feet equal? " + feetResult);

        // Compare Inches
        boolean inchResult = compareInches(inch1, inch2);
        System.out.println("Inches equal? " + inchResult);

        System.out.println("Program continues...");
    }
}