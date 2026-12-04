import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MachineryRiskMapperTest {

    @Test
    void testWornRiskFactor() {
        assertEquals(1.3, MachineryRiskMapper.getRiskFactor("Worn"), 0.001);
    }

    @Test
    void testFaultyRiskFactor() {
        assertEquals(2.0, MachineryRiskMapper.getRiskFactor("Faulty"), 0.001);
    }

    @Test
    void testCriticalRiskFactor() {
        assertEquals(3.0, MachineryRiskMapper.getRiskFactor("Critical"), 0.001);
    }

    @Test
    void testUnsupportedStateThrowsException() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> MachineryRiskMapper.getRiskFactor("Broken")
        );
        assertEquals("Unsupported machinery state: Broken", exception.getMessage());
    }
}
