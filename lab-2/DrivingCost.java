import java.util.Scanner;

class DrivingCost {
    public static void main(String[] args) 
    {

        Scanner sc = new Scanner(System.in);

        // User inputs
        System.out.print("Enter total miles driven per day: ");
        double miles = sc.nextDouble();

        System.out.print("Enter cost per gallon of gasoline: ");
        double costPerGallon = sc.nextDouble();

        System.out.print("Enter average miles per gallon: ");
        double milesPerGallon = sc.nextDouble();

        System.out.print("Enter parking fees per day: ");
        double parkingFees = sc.nextDouble();

        System.out.print("Enter tolls per day: ");
        double tolls = sc.nextDouble();

        // Calculation
        double fuelCost = (miles / milesPerGallon) * costPerGallon;
        double totalCost = fuelCost + parkingFees + tolls;

        // Output
        System.out.println("\nYour daily driving cost is: ₹" + totalCost);

        sc.close();
    }
}
