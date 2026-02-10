import java.util.Scanner;

class X 
{
    int i, j;

    X(int i, int j) 
    {
        this.i = i;
        this.j = j;
    }

    int finalSum() 
    {
        return i + j;
    }
}

class Y extends X 
{

    Y(int i, int j) 
    {
        super(i, j);
    }

    int findProduct() 
    {
        return i * j;
    }
}

class Z extends Y 
{

    Z(int i, int j) 
    {
        super(i, j);
    }

    int findDifference() 
    {
        return i - j;
    }
}

public class MultilevelInheritanceDemo 
{
    public static void main(String[] args) 
    {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        Z obj = new Z(a, b);

        System.out.println("Sum = " + obj.finalSum());
        System.out.println("Difference = " + obj.findDifference());
        System.out.println("Product = " + obj.findProduct());

        sc.close();
    }
}

