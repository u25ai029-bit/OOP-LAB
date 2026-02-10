import java.util.Scanner;

// Parent class
class Figure 
{
    double r, a, v;

    public void dispArea() 
    {
        System.out.println("Area = " + a);
    }

    public void dispVolume() 
    {
        System.out.println("Volume = " + v);
    }
}

// Child class
class Cone extends Figure 
{
    double h, s;

    public void calcArea() 
    {
        a = (3.142 * r * s) + (3.142 * r * r);
    }

    public void calcVolume() 
    {
        v = (3.142 * r * r * h) / 3;
    }
}

// Main class
public class InheritanceDemo 
{
    public static void main(String[] args) 
    {

        Scanner sc = new Scanner(System.in);
        Cone c = new Cone();

        System.out.print("Enter radius: ");
        c.r = sc.nextDouble();

        System.out.print("Enter height: ");
        c.h = sc.nextDouble();

        System.out.print("Enter slant height: ");
        c.s = sc.nextDouble();

        c.calcArea();
        c.calcVolume();

        c.dispArea();
        c.dispVolume();
    }
}
