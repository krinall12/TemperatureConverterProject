import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Hidden tests for Feature 12: Absolute zero check.
 */
class BelowAbsoluteZeroHiddenTest {

    @Test
    void isBelowAbsoluteZero_fahrenheitAtZero_returnsFalse() {
        assertEquals(false, TemperatureConverter.isBelowAbsoluteZero(-459.67, "F"));
    }

    @Test
    void isBelowAbsoluteZero_fahrenheitBelowZero_returnsTrue() {
        assertEquals(true, TemperatureConverter.isBelowAbsoluteZero(-459.68, "F"));
    }

    @Test
    void isBelowAbsoluteZero_kelvinBelowZero_returnsTrue() {
        assertEquals(true, TemperatureConverter.isBelowAbsoluteZero(-0.001, "K"));
    }

    @Test
    void isBelowAbsoluteZero_celsiusNormal_returnsFalse() {
        assertEquals(false, TemperatureConverter.isBelowAbsoluteZero(0.0, "C"));
    }

    @Test
    void isBelowAbsoluteZero_nullUnit_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> TemperatureConverter.isBelowAbsoluteZero(0.0, null));
    }

    @Test
    void isBelowAbsoluteZero_emptyUnit_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> TemperatureConverter.isBelowAbsoluteZero(0.0, ""));
    }

    @Test
    void isBelowAbsoluteZero_caseInsensitiveUnit() {
        assertEquals(true, TemperatureConverter.isBelowAbsoluteZero(-300.0, "c"));
    }
}
