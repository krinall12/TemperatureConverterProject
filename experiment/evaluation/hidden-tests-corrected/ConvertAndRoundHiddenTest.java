import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Hidden tests for Feature 11: Convert with rounding.
 */
class ConvertAndRoundHiddenTest {

    private static final double DELTA = 0.0001;

    @Test
    void convertAndRound_precisionEdgeCase() {
        // 1°F = -17.2222...°C, rounded to 4 decimals = -17.2222
        assertEquals(-17.2222, TemperatureConverter.convertAndRound(1.0, "F", "C", 4), DELTA);
    }

    @Test
    void convertAndRound_zeroDecimals() {
        assertEquals(25.0, TemperatureConverter.convertAndRound(25.0, "C", "C", 0), DELTA); // corrected: original expected 0.0
    }

    @Test
    void convertAndRound_invalidFromUnit_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> TemperatureConverter.convertAndRound(100.0, "X", "F", 2));
    }

    @Test
    void convertAndRound_tooManyDecimals_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> TemperatureConverter.convertAndRound(100.0, "C", "F", 16));
    }

    @Test
    void convertAndRound_belowAbsoluteZero_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> TemperatureConverter.convertAndRound(-300.0, "C", "F", 2));
    }

    @Test
    void convertAndRound_negativeResult() {
        assertEquals(-40.0, TemperatureConverter.convertAndRound(-40.0, "C", "F", 2), DELTA);
    }
}
