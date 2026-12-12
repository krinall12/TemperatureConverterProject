import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Hidden tests for Feature 9: Generic convert with unit handling.
 */
class ConvertGenericHiddenTest {

    private static final double DELTA = 0.0001;

    @Test
    void convert_fahrenheitToKelvin() {
        assertEquals(373.15, TemperatureConverter.convert(212.0, "F", "K"), DELTA);
    }

    @Test
    void convert_kelvinToCelsius() {
        assertEquals(0.0, TemperatureConverter.convert(273.15, "K", "C"), DELTA);
    }

    @Test
    void convert_caseInsensitiveUnits() {
        assertEquals(212.0, TemperatureConverter.convert(100.0, "c", "f"), DELTA);
    }

    @Test
    void convert_nullFromUnit_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> TemperatureConverter.convert(100.0, null, "F"));
    }

    @Test
    void convert_nullToUnit_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> TemperatureConverter.convert(100.0, "C", null));
    }

    @Test
    void convert_emptyFromUnit_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> TemperatureConverter.convert(100.0, "", "F"));
    }

    @Test
    void convert_belowAbsoluteZero_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> TemperatureConverter.convert(-300.0, "C", "F"));
    }
}
