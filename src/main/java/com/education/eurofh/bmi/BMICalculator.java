package com.education.eurofh.bmi;
public class BMICalculator {
    public int calculateBMI(int weightInKG, int heightInCM) {
        return
                (10000 * weightInKG) / (heightInCM * heightInCM);
    }
}