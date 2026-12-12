import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Locale;
import java.util.regex.Pattern;

/**
 * Converts temperatures between Celsius, Fahrenheit and Kelvin.
 * See docs/FEATURES.md for the specification of every feature.
 */
public class TemperatureConverter {

    private static final double ABS_ZERO_C = -273.15;
    private static final double ABS_ZERO_F = -459.67;
    private static final double ABS_ZERO_K = 0.0;
    private static final int MAX_DECIMALS = 15;

    private static final Pattern NUMBER = Pattern.compile("[+-]?(\\d+(\\.\\d*)?|\\.\\d+)([eE][+-]?\\d+)?");

    // F = (C x 9/5) + 32   (Feature 4)
    public static double celsiusToFahrenheit(double celsius) {
        requireNotBelow(celsius, ABS_ZERO_C, "Celsius");
        return (celsius * 9.0 / 5.0) + 32;
    }

    // C = (F - 32) x 5/9   (Feature 5)
    public static double fahrenheitToCelsius(double fahrenheit) {
        requireNotBelow(fahrenheit, ABS_ZERO_F, "Fahrenheit");
        return (fahrenheit - 32) * (5.0 / 9.0);
    }

    // K = C + 273.15       (Feature 6)
    public static double celsiusToKelvin(double celsius) {
        requireNotBelow(celsius, ABS_ZERO_C, "Celsius");
        return celsius + 273.15;
    }

    // Feature 1: Kelvin to Celsius
    public static double kelvinToCelsius(double kelvin) {
        requireNotBelow(kelvin, ABS_ZERO_K, "Kelvin");
        return kelvin - 273.15;
    }

    // Feature 2: Kelvin to Fahrenheit
    public static double kelvinToFahrenheit(double kelvin) {
        requireNotBelow(kelvin, ABS_ZERO_K, "Kelvin");
        return (kelvin - 273.15) * 9.0 / 5.0 + 32;
    }

    // Feature 3: Fahrenheit to Kelvin
    public static double fahrenheitToKelvin(double fahrenheit) {
        requireNotBelow(fahrenheit, ABS_ZERO_F, "Fahrenheit");
        return (fahrenheit - 32) * 5.0 / 9.0 + 273.15;
    }

    // Feature 7: Round to N decimals (half up, like Math.round, but on the decimal value)
    public static double roundResult(double value, int decimals) {
        if (decimals < 0 || decimals > MAX_DECIMALS) {
            throw new IllegalArgumentException("decimals must be between 0 and " + MAX_DECIMALS + ": " + decimals);
        }
        if (Double.isNaN(value) || Double.isInfinite(value)) {
            return value;
        }
        BigDecimal bd = new BigDecimal(Double.toString(value));
        // Math.round semantics: ties go toward positive infinity.
        RoundingMode mode = value >= 0 ? RoundingMode.HALF_UP : RoundingMode.HALF_DOWN;
        double result = bd.setScale(decimals, mode).doubleValue();
        return result == 0.0 ? 0.0 : result;
    }

    // Feature 8: Parse a string like "25C"
    public static Temperature parseTemperature(String input) {
        if (input == null) {
            throw new IllegalArgumentException("input must not be null");
        }
        String s = input.trim();
        if (s.isEmpty()) {
            throw new IllegalArgumentException("input must not be empty");
        }
        String unit = String.valueOf(s.charAt(s.length() - 1)).toUpperCase(Locale.ROOT);
        if (!isValidUnit(unit)) {
            throw new IllegalArgumentException("missing or unrecognized unit in: " + input);
        }
        String number = s.substring(0, s.length() - 1).trim();
        if (number.isEmpty() || !NUMBER.matcher(number).matches()) {
            throw new IllegalArgumentException("invalid number in: " + input);
        }
        double value;
        try {
            value = Double.parseDouble(number);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("invalid number in: " + input, e);
        }
        return new Temperature(value, unit);
    }

    // Feature 9: Generic converter
    public static double convert(double value, String fromUnit, String toUnit) {
        String from = normalizeUnit(fromUnit);
        String to = normalizeUnit(toUnit);
        if (belowAbsoluteZero(value, from)) {
            throw new IllegalArgumentException("value " + value + " is below absolute zero for unit " + from);
        }
        if (from.equals(to)) {
            return value;
        }
        switch (from + to) {
            case "CF": return celsiusToFahrenheit(value);
            case "CK": return celsiusToKelvin(value);
            case "FC": return fahrenheitToCelsius(value);
            case "FK": return fahrenheitToKelvin(value);
            case "KC": return kelvinToCelsius(value);
            case "KF": return kelvinToFahrenheit(value);
            default: throw new IllegalArgumentException("unsupported conversion " + from + " to " + to);
        }
    }

    // Feature 10: Convert a list of values
    public static double[] convertAll(double[] values, String from, String to) {
        if (values == null) {
            throw new IllegalArgumentException("values must not be null");
        }
        normalizeUnit(from);
        normalizeUnit(to);
        double[] result = new double[values.length];
        for (int i = 0; i < values.length; i++) {
            result[i] = convert(values[i], from, to);
        }
        return result;
    }

    // Feature 11: Convert with rounding
    public static double convertAndRound(double value, String from, String to, int decimals) {
        if (decimals < 0 || decimals > MAX_DECIMALS) {
            throw new IllegalArgumentException("decimals must be between 0 and " + MAX_DECIMALS + ": " + decimals);
        }
        return roundResult(convert(value, from, to), decimals);
    }

    // Feature 12: Absolute zero check
    public static boolean isBelowAbsoluteZero(double value, String unit) {
        return belowAbsoluteZero(value, normalizeUnit(unit));
    }

    // ---- helpers ----

    private static void requireNotBelow(double value, double limit, String unitName) {
        if (Double.isNaN(value) || value < limit) {
            throw new IllegalArgumentException(unitName + " value " + value + " is below absolute zero (" + limit + ")");
        }
    }

    private static boolean belowAbsoluteZero(double value, String normalizedUnit) {
        switch (normalizedUnit) {
            case "C": return value < ABS_ZERO_C;
            case "F": return value < ABS_ZERO_F;
            case "K": return value < ABS_ZERO_K;
            default: throw new IllegalArgumentException("invalid unit: " + normalizedUnit);
        }
    }

    private static boolean isValidUnit(String upper) {
        return "C".equals(upper) || "F".equals(upper) || "K".equals(upper);
    }

    private static String normalizeUnit(String unit) {
        if (unit == null) {
            throw new IllegalArgumentException("unit must not be null");
        }
        String u = unit.trim().toUpperCase(Locale.ROOT);
        if (u.isEmpty()) {
            throw new IllegalArgumentException("unit must not be empty");
        }
        if (!isValidUnit(u)) {
            throw new IllegalArgumentException("invalid unit: " + unit);
        }
        return u;
    }
}
