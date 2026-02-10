import java.util.Scanner;

class Matrix3D_1D {

    static int X, Y, Z;

    static void set(int value, int x, int y, int z, int[] arr) {
        int index = x * (Y * Z) + y * Z + z;
        arr[index] = value;
    }

    static int get(int x, int y, int z, int[] arr) {
        int index = x * (Y * Z) + y * Z + z;
        return arr[index];
    }

    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter X Y Z size: ");
        X = sc.nextInt();
        Y = sc.nextInt();
        Z = sc.nextInt();

        int[] arr = new int[X * Y * Z];

        System.out.print("Enter index x y z: ");
        int x = sc.nextInt();
        int y = sc.nextInt();
        int z = sc.nextInt();

        System.out.print("Enter value: ");
        int value = sc.nextInt();

        set(value, x, y, z, arr);
        System.out.println("Stored value = " + get(x, y, z, arr));
    }
}