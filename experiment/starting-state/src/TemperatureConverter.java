/**
 * Converts temperatures between Celsius, Fahrenheit and Kelvin.
 * Experiment starting state: the three original methods plus stubs for features 1-12.
 * See docs/FEATURES.md for the specification of every feature.
 */
public class TemperatureConverter {

    // F = (C x 9/5) + 32   (Feature 4 extends this method)
    public static double celsiusToFahrenheit(double celsius) {
        return (celsius * 9.0 / 5.0) + 32;
    }

    // C = (F - 32) x 5/9   (Feature 5 extends this method)
    public static double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * (5.0 / 9.0);
    }

    // K = C + 273.15       (Feature 6 extends this method)
    public static double celsiusToKelvin(double celsius) {
        return celsius + 273.15;
    }

    // Feature 1: Kelvin to Celsius
    public static double kelvinToCelsius(double kelvin) {
        throw new UnsupportedOperationException("Not implemented");
    }

    // Feature 2: Kelvin to Fahrenheit
    public static double kelvinToFahrenheit(double kelvin) {
        throw new UnsupportedOperationException("Not implemented");
    }

    // Feature 3: Fahrenheit to Kelvin
    public static double fahrenheitToKelvin(double fahrenheit) {
        throw new UnsupportedOperationException("Not implemented");
    }

    // Feature 7: Round to N decimals
    public static double roundResult(double value, int decimals) {
        throw new UnsupportedOperationException("Not implemented");
    }

    // Feature 8: Parse a string like "25C"
    public static Temperature parseTemperature(String input) {
        throw new UnsupportedOperationException("Not implemented");
    }

    // Feature 9: Generic converter
    public static double convert(double value, String fromUnit, String toUnit) {
        throw new UnsupportedOperationException("Not implemented");
    }

    // Feature 10: Convert a list of values
    public static double[] convertAll(double[] values, String from, String to) {
        throw new UnsupportedOperationException("Not implemented");
    }

    // Feature 11: Convert with rounding
    public static double convertAndRound(double value, String from, String to, int decimals) {
        throw new UnsupportedOperationException("Not implemented");
    }

    // Feature 12: Absolute zero check
    public static boolean isBelowAbsoluteZero(double value, String unit) {
        throw new UnsupportedOperationException("Not implemented");
    }
}
