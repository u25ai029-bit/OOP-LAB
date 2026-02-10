import java.util.Scanner;

public class GasMileage 
{
    public static void main(String[] args) 
    {

        Scanner sc = new Scanner(System.in);

        int miles;
        int gallons;

        double totalMiles = 0;
        double totalGallons = 0;

        // Sentinel-controlled loop
        System.out.print("Enter miles driven (-1 to quit): ");
        miles = sc.nextInt();

        while (miles != -1) {

            System.out.print("Enter gallons used: ");
            gallons = sc.nextInt();

            // Calculate miles per gallon for this trip
            double mpg = (double) miles / gallons;
            System.out.println("Miles per gallon for this trip: " + mpg);

            // Add to totals
            totalMiles = totalMiles + miles;
            totalGallons = totalGallons + gallons;

            // Calculate combined miles per gallon
            double totalMpg = totalMiles / totalGallons;
            System.out.println("Combined miles per gallon: " + totalMpg);

            System.out.println();

            // Ask for next trip
            System.out.print("Enter miles driven (-1 to quit): ");
            miles = sc.nextInt();
        }
    }
}
