import java.util.Scanner;

class Date 
{

    // Instance variables
    private int month;
    private int day;
    private int year;

    // Constructor
    public Date(int month, int day, int year) 
    {
        this.month = month;
        this.day = day;
        this.year = year;
    }

    // Setters
    public void setMonth(int month) 
    {
        this.month = month;
    }

    public void setDay(int day) 
    {
        this.day = day;
    }

    public void setYear(int year) 
    {
        this.year = year;
    }

    // Getters
    public int getMonth() 
    {
        return month;
    }

    public int getDay() 
    {
        return day;
    }

    public int getYear() 
    {
        return year;
    }

    // Method to display date
    public void displayDate() 
    {
        System.out.println(month + "/" + day + "/" + year);
    }
}

// Test class
public class DateTest 
{
    public static void main(String[] args) 
    {

        Scanner sc = new Scanner(System.in);

        // User input
        System.out.print("Enter month: ");
        int month = sc.nextInt();

        System.out.print("Enter day: ");
        int day = sc.nextInt();

        System.out.print("Enter year: ");
        int year = sc.nextInt();

        // Create Date object
        Date d = new Date(month, day, year);

        // Display date
        System.out.print("Date is: ");
        d.displayDate();
    }
}


