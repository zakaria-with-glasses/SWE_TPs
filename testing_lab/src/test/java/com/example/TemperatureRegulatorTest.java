import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

import com.example.TemperatureRegulator;

public class TemperatureRegulatorTest {
    TemperatureRegulator regulator = new TemperatureRegulator();

    @Test
    void belowLowerBoundary() {
        assertEquals(TemperatureRegulator.Action.HEAT, regulator.compute(19.49, 20));
    }

    @Test
    void atLowerBoundary() {
        assertEquals(TemperatureRegulator.Action.STANDBY, regulator.compute(19.50, 20));
    }

    @Test
    void aboveLowerBoundary() {
        assertEquals(TemperatureRegulator.Action.STANDBY, regulator.compute(19.51, 20));
    }

    @Test
    void atTarget() {
        assertEquals(TemperatureRegulator.Action.STANDBY, regulator.compute(20, 20));
    }

    @Test
    void belowUpperBoundary() {
        assertEquals(TemperatureRegulator.Action.STANDBY, regulator.compute(20.49, 20));
    }

    @Test
    void atUpperBoundary() {
        assertEquals(TemperatureRegulator.Action.STANDBY, regulator.compute(20.50, 20));
    }

    @Test
    void aboveUpperBoundary() {
        assertEquals(TemperatureRegulator.Action.COOL, regulator.compute(20.51, 20));
    }

    @Test
    void justBelowLowerBoundary() {
        assertEquals(TemperatureRegulator.Action.HEAT, regulator.compute(0.49999999999999994, 1));
    }

    @Test
    void justAboveUpperBoundary() {
        assertEquals(TemperatureRegulator.Action.COOL, regulator.compute(-0.49999999999999994, -1));
    }
}
