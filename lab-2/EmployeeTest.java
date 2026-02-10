import java.util.Scanner;

public class EmployeeTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input for Employee 1
        System.out.println("Enter first employee details:");
        System.out.print("First Name: ");
        String fName1 = sc.nextLine();
        System.out.print("Last Name: ");
        String lName1 = sc.nextLine();
        System.out.print("Monthly Salary: ");
        double salary1 = sc.nextDouble();
        sc.nextLine(); // consume newline

        Employee emp1 = new Employee(fName1, lName1, salary1);

        // Input for Employee 2
        System.out.println("\nEnter second employee details:");
        System.out.print("First Name: ");
        String fName2 = sc.nextLine();
        System.out.print("Last Name: ");
        String lName2 = sc.nextLine();
        System.out.print("Monthly Salary: ");
        double salary2 = sc.nextDouble();

        Employee emp2 = new Employee(fName2, lName2, salary2);

        // Display yearly salary before hike
        System.out.println("\nYearly salaries before hike:");
        System.out.println(emp1.getFirstName() + " " + emp1.getLastName() + ": " + emp1.yearlySalary());
        System.out.println(emp2.getFirstName() + " " + emp2.getLastName() + ": " + emp2.yearlySalary());

        // Apply 10% hike
        emp1.giveRaise();
        emp2.giveRaise();

        // Display yearly salary after hike
        System.out.println("\nYearly salaries after 10% hike:");
        System.out.println(emp1.getFirstName() + " " + emp1.getLastName() + ": " + emp1.yearlySalary());
        System.out.println(emp2.getFirstName() + " " + emp2.getLastName() + ": " + emp2.yearlySalary());

        sc.close();
    }
}
