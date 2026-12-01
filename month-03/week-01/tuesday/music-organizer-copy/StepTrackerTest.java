

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class StepTrackerTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class StepTrackerTest
{
    @Test
    public void testInitialStepsAreZero(){
       StepTracker step = new StepTracker(); 
       assertEquals(0, step.getTotalSteps());
    }
    
    @Test
    public void testRecordValidSteps(){
       StepTracker step = new StepTracker(); 
       step.recordSteps(0, 5000);
       step.recordSteps(6, 7500);
       assertEquals(12500, step.getTotalSteps());
    }
    
    @Test
    public void testInvalidOrNegativeStepsAreRejected(){
       StepTracker step = new StepTracker(); 
       assertFalse(step.recordSteps(-1,3000));
       assertFalse(step.recordSteps(1,-3000));
       assertFalse(step.recordSteps(2,-200));
       assertEquals(0, step.getTotalSteps());
    }
}
