import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

class FactoryRobotUC7Test {

    @Test
    void testCalculateHazardRiskWorn() {
        double result = FactoryRobotUC7.calculateHazardRisk(0.85, 10, "Worn");
        assertEquals(15.25, result, 0.001);
    }

    @Test
    void testCalculateHazardRiskFaulty() {
        double result = FactoryRobotUC7.calculateHazardRisk(0.5, 10, "Faulty");
        assertEquals(27.5, result, 0.001);
    }

    @Test
    void testCalculateHazardRiskCritical() {
        double result = FactoryRobotUC7.calculateHazardRisk(0.85, 10, "Critical");
        assertEquals(32.25, result, 0.001);
    }

    @Test
    void testInvalidPrecisionLow() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> FactoryRobotUC7.calculateHazardRisk(-0.1, 10, "Worn")
        );
        assertEquals("Invalid arm precision", exception.getMessage());
    }

    @Test
    void testInvalidPrecisionHigh() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> FactoryRobotUC7.calculateHazardRisk(1.5, 10, "Worn")
        );
        assertEquals("Invalid arm precision", exception.getMessage());
    }

    @Test
    void testInvalidDensity() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> FactoryRobotUC7.calculateHazardRisk(0.85, -1, "Worn")
        );
        assertEquals("Invalid worker density", exception.getMessage());
    }

    @Test
    void testUnsupportedMachineryState() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> FactoryRobotUC7.calculateHazardRisk(0.85, 10, "Unknown")
        );
        assertEquals("Unsupported machinery state: Unknown", exception.getMessage());
    }

    @Test
    void testMainOutput() {
        PrintStream original = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try {
            System.setOut(new PrintStream(output));
            FactoryRobotUC7.main(new String[]{});
            assertEquals("Hazard Risk Score: 32.25", output.toString().trim());
        } finally {
            System.setOut(original);
        }
    }
}
