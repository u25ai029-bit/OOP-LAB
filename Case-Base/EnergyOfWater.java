import java.util.Scanner;

class EnergyOfWater {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter weight of water in kg: ");
        double m = sc.nextDouble();

        System.out.print("Enter initial temperature (°C): ");
        double t1 = sc.nextDouble();

        System.out.print("Enter final temperature (°C): ");
        double t2 = sc.nextDouble();

        double Q = m * (t2 - t1) * 4184;

        System.out.println("Energy required = " + Q + " joules");
    }
}
