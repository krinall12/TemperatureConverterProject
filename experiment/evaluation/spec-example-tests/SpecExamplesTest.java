import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/** Every worked example in docs/FEATURES.md, as one test each (generated). */
class SpecExamplesTest {
    @Test
    void ex01_kelvinToCelsius() { assertEquals(-273.15, TemperatureConverter.kelvinToCelsius(0.0), 1e-4); }

    @Test
    void ex02_kelvinToCelsius() { assertEquals(0.0, TemperatureConverter.kelvinToCelsius(273.15), 1e-4); }

    @Test
    void ex03_kelvinToCelsius() { assertEquals(100.0, TemperatureConverter.kelvinToCelsius(373.15), 1e-4); }

    @Test
    void ex04_kelvinToFahrenheit() { assertEquals(-459.67, TemperatureConverter.kelvinToFahrenheit(0.0), 1e-4); }

    @Test
    void ex05_kelvinToFahrenheit() { assertEquals(32.0, TemperatureConverter.kelvinToFahrenheit(273.15), 1e-4); }

    @Test
    void ex06_kelvinToFahrenheit() { assertEquals(212.0, TemperatureConverter.kelvinToFahrenheit(373.15), 1e-4); }

    @Test
    void ex07_fahrenheitToKelvin() { assertEquals(0.0, TemperatureConverter.fahrenheitToKelvin(-459.67), 1e-4); }

    @Test
    void ex08_fahrenheitToKelvin() { assertEquals(273.15, TemperatureConverter.fahrenheitToKelvin(32.0), 1e-4); }

    @Test
    void ex09_fahrenheitToKelvin() { assertEquals(373.15, TemperatureConverter.fahrenheitToKelvin(212.0), 1e-4); }

    @Test
    void ex10_celsiusToFahrenheit() { TemperatureConverter.celsiusToFahrenheit(-273.15); }

    @Test
    void ex11_celsiusToFahrenheit() { assertThrows(IllegalArgumentException.class, () -> TemperatureConverter.celsiusToFahrenheit(-273.16)); }

    @Test
    void ex12_celsiusToFahrenheit() { assertThrows(IllegalArgumentException.class, () -> TemperatureConverter.celsiusToFahrenheit(-300.0)); }

    @Test
    void ex13_fahrenheitToCelsius() { TemperatureConverter.fahrenheitToCelsius(-459.67); }

    @Test
    void ex14_fahrenheitToCelsius() { assertThrows(IllegalArgumentException.class, () -> TemperatureConverter.fahrenheitToCelsius(-459.68)); }

    @Test
    void ex15_fahrenheitToCelsius() { assertThrows(IllegalArgumentException.class, () -> TemperatureConverter.fahrenheitToCelsius(-500.0)); }

    @Test
    void ex16_kelvinToCelsius() { TemperatureConverter.kelvinToCelsius(0.0); }

    @Test
    void ex17_kelvinToCelsius() { assertThrows(IllegalArgumentException.class, () -> TemperatureConverter.kelvinToCelsius(-0.0001)); }

    @Test
    void ex18_celsiusToKelvin() { TemperatureConverter.celsiusToKelvin(-273.15); }

    @Test
    void ex19_celsiusToKelvin() { assertThrows(IllegalArgumentException.class, () -> TemperatureConverter.celsiusToKelvin(-273.16)); }

    @Test
    void ex20_roundResult() { assertEquals(3.14, TemperatureConverter.roundResult(3.14159, 2), 1e-4); }

    @Test
    void ex21_roundResult() { assertEquals(3.0, TemperatureConverter.roundResult(3.14159, 0), 1e-4); }

    @Test
    void ex22_roundResult() { assertEquals(2.56, TemperatureConverter.roundResult(2.555, 2), 1e-4); }

    @Test
    void ex23_roundResult() { assertEquals(0.0, TemperatureConverter.roundResult(0.0, 5), 1e-4); }

    @Test
    void ex24_parseTemperature() { Temperature t=TemperatureConverter.parseTemperature("0C"); assertEquals(0.0, t.value(), 1e-4); assertEquals("C", t.unit()); }

    @Test
    void ex25_parseTemperature() { Temperature t=TemperatureConverter.parseTemperature("-273.15k"); assertEquals(-273.15, t.value(), 1e-4); assertEquals("K", t.unit()); }

    @Test
    void ex26_parseTemperature() { Temperature t=TemperatureConverter.parseTemperature("100.5F"); assertEquals(100.5, t.value(), 1e-4); assertEquals("F", t.unit()); }

    @Test
    void ex27_convert() { assertEquals(212.0, TemperatureConverter.convert(100.0, "C", "F"), 1e-4); }

    @Test
    void ex28_convert() { assertEquals(273.15, TemperatureConverter.convert(0.0, "C", "K"), 1e-4); }

    @Test
    void ex29_convert() { assertEquals(373.15, TemperatureConverter.convert(212.0, "F", "K"), 1e-4); }

    @Test
    void ex30_convert() { assertEquals(100.0, TemperatureConverter.convert(100.0, "C", "C"), 1e-4); }

    @Test
    void ex31_convertAll() { assertArrayEquals(new double[]{32.0, 212.0}, TemperatureConverter.convertAll(new double[]{0, 100}, "C", "F"), 1e-4); }

    @Test
    void ex32_convertAll() { assertArrayEquals(new double[]{}, TemperatureConverter.convertAll(new double[]{}, "C", "F"), 1e-4); }

    @Test
    void ex33_convertAndRound() { assertEquals(-17.22, TemperatureConverter.convertAndRound(1.0, "F", "C", 2), 1e-4); }

    @Test
    void ex34_convertAndRound() { assertEquals(212.0, TemperatureConverter.convertAndRound(100.0, "C", "F", 0), 1e-4); }

    @Test
    void ex35_convertAndRound() { assertEquals(273.150, TemperatureConverter.convertAndRound(0.0, "C", "K", 3), 1e-4); }

    @Test
    void ex36_isBelowAbsoluteZero() { assertEquals(false, TemperatureConverter.isBelowAbsoluteZero(-273.15, "C")); }

    @Test
    void ex37_isBelowAbsoluteZero() { assertEquals(true, TemperatureConverter.isBelowAbsoluteZero(-273.16, "C")); }

    @Test
    void ex38_isBelowAbsoluteZero() { assertEquals(false, TemperatureConverter.isBelowAbsoluteZero(0.0, "K")); }

    @Test
    void ex39_isBelowAbsoluteZero() { assertEquals(true, TemperatureConverter.isBelowAbsoluteZero(-0.001, "K")); }

    @Test
    void ex40_isBelowAbsoluteZero() { assertEquals(false, TemperatureConverter.isBelowAbsoluteZero(-459.67, "F")); }

    @Test
    void ex41_isBelowAbsoluteZero() { assertEquals(true, TemperatureConverter.isBelowAbsoluteZero(-459.68, "F")); }
}
