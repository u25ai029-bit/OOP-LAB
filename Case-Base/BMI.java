import java.util.Scanner;

class BMI {
    public static void main(String[] args) 
    {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter weight in pounds: ");
        double weightPound = sc.nextDouble();

        System.out.print("Enter height in inches: ");
        double heightInch = sc.nextDouble();

        double weightKg = weightPound * 0.45359237;
        double heightMeter = heightInch * 0.0254;

        double bmi = weightKg / (heightMeter * heightMeter);

        System.out.println("BMI = " + bmi);
    }
}
