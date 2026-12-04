import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

class mainTest {

    @Test
    void testValidHazardCalculation() throws RobotSafetyException {
        double result = main.FactoryRobotUC6.calculateHazardRisk(0.85, 10, 1.3);
        assertEquals(15.25, result, 0.001);
    }

    @Test
    void testInvalidPrecision() {
        RobotSafetyException exception = assertThrows(
                RobotSafetyException.class,
                () -> main.FactoryRobotUC6.calculateHazardRisk(1.5, 10, 1.3)
        );
        assertEquals("Arm precision must be between 0 and 1", exception.getMessage());
    }

    @Test
    void testInvalidDensity() {
        RobotSafetyException exception = assertThrows(
                RobotSafetyException.class,
                () -> main.FactoryRobotUC6.calculateHazardRisk(0.85, -5, 1.3)
        );
        assertEquals("Worker density cannot be negative", exception.getMessage());
    }

    @Test
    void testMainOutput() {
        PrintStream original = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try {
            System.setOut(new PrintStream(output));
            main.FactoryRobotUC6.main(new String[]{});
            assertEquals("Hazard Risk Score: 15.25", output.toString().trim());
        } finally {
            System.setOut(original);
        }
    }
}
