import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RobotSafetyExceptionTest {

    @Test
    void testExceptionMessageAndType() {
        RobotSafetyException exception = new RobotSafetyException("Safety threshold exceeded");
        assertEquals("Safety threshold exceeded", exception.getMessage());
        assertInstanceOf(Exception.class, exception);
    }
}
