import com.education.eurofh.bmi.BMICalculator;
public class Main {
    public static void main(String[] args) {
        int heightInCM = 183;
        int weightInKG = 80;
        int bmi = new BMICalculator()
                .calculateBMI(weightInKG, heightInCM);
        System.out.printf("""
                        Input height in centimeters: %s
                        Input weight in kilogram: %s
                        The Body Mass Index (BMI) is %s kg/m2
                        """, heightInCM, weightInKG,bmi);
    }
}