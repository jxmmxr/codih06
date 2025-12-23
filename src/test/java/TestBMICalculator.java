import com.education.eurofh.bmi.BMICalculator;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class TestBMICalculator {
    private BMICalculator myBmiCalculator;

    @Before
    public void before() {
        myBmiCalculator = new BMICalculator();
    }

    @After
    public void after() {
        myBmiCalculator = null;
    }

    @Test
    public void testCalculateBMI_1() {
        int heightInCM = 183;
        int weightInKG = 80;
        int bmiExpected = 23;
        int bmiCalculated = new BMICalculator()
                .calculateBMI(weightInKG, heightInCM);
        assertEquals(bmiExpected, bmiCalculated);
    }
}