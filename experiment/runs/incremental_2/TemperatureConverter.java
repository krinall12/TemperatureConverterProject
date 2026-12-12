/**
 * Converts temperatures between Celsius, Fahrenheit and Kelvin.
 * Experiment starting state: the three original methods plus stubs for features 1-12.
 * See docs/FEATURES.md for the specification of every feature.
 */
public class TemperatureConverter {

    // F = (C x 9/5) + 32   (Feature 4 extends this method)
    public static double celsiusToFahrenheit(double celsius) {
        if (celsius < -273.15) {
            throw new IllegalArgumentException("Celsius cannot be below -273.15");
        }
        return (celsius * 9.0 / 5.0) + 32;
    }

    // C = (F - 32) x 5/9   (Feature 5 extends this method)
    public static double fahrenheitToCelsius(double fahrenheit) {
        if (fahrenheit < -459.67) {
            throw new IllegalArgumentException("Fahrenheit cannot be below -459.67");
        }
        return (fahrenheit - 32) * (5.0 / 9.0);
    }

    // K = C + 273.15       (Feature 6 extends this method)
    public static double celsiusToKelvin(double celsius) {
        if (celsius < -273.15) {
            throw new IllegalArgumentException("Celsius cannot be below -273.15");
        }
        return celsius + 273.15;
    }

    // Feature 1: Kelvin to Celsius
    public static double kelvinToCelsius(double kelvin) {
        if (kelvin < 0) {
            throw new IllegalArgumentException("Kelvin cannot be negative");
        }
        return kelvin - 273.15;
    }

    // Feature 2: Kelvin to Fahrenheit
    public static double kelvinToFahrenheit(double kelvin) {
        return kelvinToCelsius(kelvin) * 9.0 / 5.0 + 32;
    }

    // Feature 3: Fahrenheit to Kelvin
    public static double fahrenheitToKelvin(double fahrenheit) {
        if (fahrenheit < -459.67) {
            throw new IllegalArgumentException("Fahrenheit cannot be below -459.67");
        }
        return (fahrenheit - 32) * 5.0 / 9.0 + 273.15;
    }

    // Feature 7: Round to N decimals
    public static double roundResult(double value, int decimals) {
        if (decimals < 0) {
            throw new IllegalArgumentException("Decimals cannot be negative");
        }
        double factor = Math.pow(10, decimals);
        return Math.round(value * factor) / factor;
    }

    // Feature 8: Parse a string like "25C"
    public static Temperature parseTemperature(String input) {
        if (input == null) {
            throw new IllegalArgumentException("Input cannot be null");
        }
        String unit = input.substring(input.length() - 1).toUpperCase();
        double value = Double.parseDouble(input.substring(0, input.length() - 1));
        return new Temperature(value, unit);
    }

    // Feature 9: Generic converter
    public static double convert(double value, String fromUnit, String toUnit) {
        double celsius = toCelsius(value, fromUnit);
        return fromCelsius(celsius, toUnit);
    }

    private static double toCelsius(double value, String unit) {
        switch (unit) {
            case "C": return value;
            case "F": return fahrenheitToCelsius(value);
            case "K": return kelvinToCelsius(value);
            default: throw new IllegalArgumentException("Unknown unit: " + unit);
        }
    }

    private static double fromCelsius(double celsius, String unit) {
        switch (unit) {
            case "C": return celsius;
            case "F": return celsiusToFahrenheit(celsius);
            case "K": return celsiusToKelvin(celsius);
            default: throw new IllegalArgumentException("Unknown unit: " + unit);
        }
    }

    // Feature 10: Convert a list of values
    public static double[] convertAll(double[] values, String from, String to) {
        if (values == null) {
            throw new IllegalArgumentException("Values cannot be null");
        }
        double[] result = new double[values.length];
        for (int i = 0; i < values.length; i++) {
            result[i] = convert(values[i], from, to);
        }
        return result;
    }

    // Feature 11: Convert with rounding
    public static double convertAndRound(double value, String from, String to, int decimals) {
        return roundResult(convert(value, from, to), decimals);
    }

    // Feature 12: Absolute zero check
    public static boolean isBelowAbsoluteZero(double value, String unit) {
        switch (unit) {
            case "C": return value < -273.15;
            case "F": return value < -459.67;
            case "K": return value < 0.0;
            default: throw new IllegalArgumentException("Unknown unit: " + unit);
        }
    }
}
