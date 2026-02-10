import java.util.Scanner;

class RunwayLength {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter take-off speed (m/s): ");
        double v = sc.nextDouble();

        System.out.print("Enter acceleration (m/s^2): ");
        double a = sc.nextDouble();

        double length = (v * v) / (2 * a);

        System.out.println("Minimum runway length = " + length + " meters");
    }
}
