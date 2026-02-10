import java.util.Scanner;

public class CreditLimitCalculator 
{
    public static void main(String[] args) 
    {

        Scanner sc = new Scanner(System.in);

        int accountNumber;
        double beginningBalance;
        double totalCharges;
        double totalCredits;
        double creditLimit;

        // Sentinel-controlled loop
        System.out.print("Enter account number (-1 to quit): ");
        accountNumber = sc.nextInt();

        while (accountNumber != -1) 
            
            
            {

            System.out.print("Enter beginning balance: ");
            beginningBalance = sc.nextDouble();

            System.out.print("Enter total charges this month: ");
            totalCharges = sc.nextDouble();

            System.out.print("Enter total credits this month: ");
            totalCredits = sc.nextDouble();

            System.out.print("Enter credit limit: ");
            creditLimit = sc.nextDouble();

            // Calculate new balance
            double newBalance = beginningBalance + totalCharges - totalCredits;

            // Display result
            System.out.println("New balance is: " + newBalance);

            if (newBalance > creditLimit) {
                System.out.println("Credit limit exceeded");
            }

            System.out.println();

            // Ask for next customer
            System.out.print("Enter account number (-1 to quit): ");
            accountNumber = sc.nextInt();
        }
    }
}
