import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Hidden tests for Feature 7: Round to N decimals.
 */
class RoundingHiddenTest {

    private static final double DELTA = 0.0001;

    @Test
    void roundResult_halfUp_roundsCorrectly() {
        assertEquals(2.56, TemperatureConverter.roundResult(2.555, 2), DELTA);
    }

    @Test
    void roundResult_negativeValue() {
        assertEquals(-3.14, TemperatureConverter.roundResult(-3.14159, 2), DELTA);
    }

    @Test
    void roundResult_tooManyDecimals_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> TemperatureConverter.roundResult(3.14, 16));
    }

    @Test
    void roundResult_maxDecimals() {
        double result = TemperatureConverter.roundResult(3.14159265358979, 15);
        assertEquals(3.14159265358979, result, 0.0);
    }

    @Test
    void roundResult_fiveDecimals() {
        assertEquals(3.14159, TemperatureConverter.roundResult(3.14159265, 5), DELTA);
    }

    @Test
    void roundResult_verySmallValue() {
        assertEquals(0.0, TemperatureConverter.roundResult(0.000001, 2), DELTA);
    }
}
