import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Hidden tests for Features 4-6: Reject values below absolute zero.
 */
class AbsoluteZeroHiddenTest {

    private static final double DELTA = 0.0001;

    // Feature 4: Reject below absolute zero (Celsius)
    @Test
    void celsiusToFahrenheit_muchBelowAbsoluteZero_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> TemperatureConverter.celsiusToFahrenheit(-300.0));
    }

    @Test
    void celsiusToFahrenheit_normalValue_works() {
        assertEquals(212.0, TemperatureConverter.celsiusToFahrenheit(100.0), DELTA);
    }

    // Feature 5: Reject below absolute zero (Fahrenheit)
    @Test
    void fahrenheitToCelsius_muchBelowAbsoluteZero_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> TemperatureConverter.fahrenheitToCelsius(-500.0));
    }

    @Test
    void fahrenheitToCelsius_normalValue_works() {
        assertEquals(37.7778, TemperatureConverter.fahrenheitToCelsius(100.0), 0.0001);
    }

    // Feature 6: Reject below absolute zero (Kelvin)
    @Test
    void celsiusToKelvin_muchBelowAbsoluteZero_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> TemperatureConverter.celsiusToKelvin(-300.0));
    }

    @Test
    void celsiusToKelvin_normalValue_works() {
        assertEquals(373.15, TemperatureConverter.celsiusToKelvin(100.0), DELTA);
    }

    @Test
    void celsiusToKelvin_justBelowAbsoluteZero_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> TemperatureConverter.celsiusToKelvin(-273.151));
    }
}
