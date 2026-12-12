import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Hidden tests for Feature 8: Parse string like "25C".
 */
class ParseTemperatureHiddenTest {

    @Test
    void parseTemperature_emptyString_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> TemperatureConverter.parseTemperature(""));
    }

    @Test
    void parseTemperature_noUnit_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> TemperatureConverter.parseTemperature("25"));
    }

    @Test
    void parseTemperature_invalidUnit_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> TemperatureConverter.parseTemperature("25X"));
    }

    @Test
    void parseTemperature_invalidNumber_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> TemperatureConverter.parseTemperature("abcC"));
    }

    @Test
    void parseTemperature_decimalKelvin() {
        Temperature t = TemperatureConverter.parseTemperature("-273.15k");
        assertEquals(-273.15, t.value(), 0.0001);
        assertEquals("K", t.unit());
    }

    @Test
    void parseTemperature_whitespace_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> TemperatureConverter.parseTemperature("  "));
    }
}
