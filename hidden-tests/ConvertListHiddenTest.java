import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

/**
 * Hidden tests for Feature 10: Convert list of values.
 */
class ConvertListHiddenTest {

    private static final double DELTA = 0.0001;

    @Test
    void convertAll_multipleValues() {
        double[] result = TemperatureConverter.convertAll(new double[]{0, 50, 100}, "C", "F");
        assertArrayEquals(new double[]{32.0, 122.0, 212.0}, result, DELTA);
    }

    @Test
    void convertAll_kelvinToCelsius() {
        double[] result = TemperatureConverter.convertAll(new double[]{273.15, 373.15}, "K", "C");
        assertArrayEquals(new double[]{0.0, 100.0}, result, DELTA);
    }

    @Test
    void convertAll_invalidFromUnit_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> TemperatureConverter.convertAll(new double[]{0}, "X", "F"));
    }

    @Test
    void convertAll_belowAbsoluteZeroInArray_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> TemperatureConverter.convertAll(new double[]{0, -300}, "C", "F"));
    }

    @Test
    void convertAll_negativeValues_valid() {
        double[] result = TemperatureConverter.convertAll(new double[]{-40, 0, 40}, "C", "F");
        assertArrayEquals(new double[]{-40.0, 32.0, 104.0}, result, DELTA);
    }
}
