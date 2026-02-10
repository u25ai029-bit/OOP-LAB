import java.util.Scanner;

public class ParkingCharges 
{

    // Method to calculate parking charges
    public static double calculateCharges(double hours) 
    {

        double charge = 2.0;   // minimum charge for up to 3 hours

        if (hours > 3) {
            charge = charge + (hours - 3) * 0.50;
        }

        // Maximum charge for 24 hours
        if (charge > 10.0) {
            charge = 10.0;
        }

        return charge;
    }

    public static void main(String[] args) 
    {

        Scanner sc = new Scanner(System.in);

        double hours;
        double totalReceipts = 0.0;

        // Sentinel-controlled loop
        System.out.print("Enter hours parked (-1 to quit): ");
        hours = sc.nextDouble();

        while (hours != -1) 
{

            double charge = calculateCharges(hours);

            System.out.println("Parking charge for this customer: $" + charge);

            // Add to total receipts
            totalReceipts = totalReceipts + charge;

            System.out.println("Running total of yesterday's receipts: $" + totalReceipts);
            System.out.println();

            // Next customer
            System.out.print("Enter hours parked (-1 to quit): ");
            hours = sc.nextDouble();
        }
    }
}

