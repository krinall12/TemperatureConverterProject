import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Hidden tests for Features 1-3: Kelvin conversions.
 */
class KelvinConversionHiddenTest {

    private static final double DELTA = 0.0001;

    // Feature 1: kelvinToCelsius
    @Test
    void kelvinToCelsius_boilingPoint_returns100() {
        assertEquals(100.0, TemperatureConverter.kelvinToCelsius(373.15), DELTA);
    }

    @Test
    void kelvinToCelsius_bodyTemp_returns37() {
        assertEquals(37.0, TemperatureConverter.kelvinToCelsius(310.15), DELTA);
    }

    @Test
    void kelvinToCelsius_verySmallNegative_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> TemperatureConverter.kelvinToCelsius(-0.0001));
    }

    @Test
    void kelvinToCelsius_largeValue() {
        assertEquals(10000.0, TemperatureConverter.kelvinToCelsius(10273.15), DELTA);
    }

    // Feature 2: kelvinToFahrenheit
    @Test
    void kelvinToFahrenheit_boilingPoint_returns212() {
        assertEquals(212.0, TemperatureConverter.kelvinToFahrenheit(373.15), DELTA);
    }

    @Test
    void kelvinToFahrenheit_bodyTemp_returns98point6() {
        assertEquals(98.6, TemperatureConverter.kelvinToFahrenheit(310.15), DELTA);
    }

    @Test
    void kelvinToFahrenheit_verySmallNegative_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> TemperatureConverter.kelvinToFahrenheit(-0.0001));
    }

    // Feature 3: fahrenheitToKelvin
    @Test
    void fahrenheitToKelvin_boilingPoint_returns373point15() {
        assertEquals(373.15, TemperatureConverter.fahrenheitToKelvin(212.0), DELTA);
    }

    @Test
    void fahrenheitToKelvin_bodyTemp_returns310point15() {
        assertEquals(310.15, TemperatureConverter.fahrenheitToKelvin(98.6), DELTA);
    }

    @Test
    void fahrenheitToKelvin_justBelowAbsoluteZero_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> TemperatureConverter.fahrenheitToKelvin(-459.68));
    }

    @Test
    void fahrenheitToKelvin_veryColdValue() {
        assertEquals(60.927778, TemperatureConverter.fahrenheitToKelvin(-350.0), DELTA); // corrected: original expected 53.15
    }
}
