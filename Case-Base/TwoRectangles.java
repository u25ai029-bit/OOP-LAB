import java.util.Scanner;

class TwoRectangles {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Rectangle 1
        System.out.print("Enter r1 center x, y, width, height: ");
        double x1 = sc.nextDouble();
        double y1 = sc.nextDouble();
        double w1 = sc.nextDouble();
        double h1 = sc.nextDouble();

        // Rectangle 2
        System.out.print("Enter r2 center x, y, width, height: ");
        double x2 = sc.nextDouble();
        double y2 = sc.nextDouble();
        double w2 = sc.nextDouble();
        double h2 = sc.nextDouble();

        // Rectangle 1 boundaries
        double r1Left = x1 - w1 / 2;
        double r1Right = x1 + w1 / 2;
        double r1Top = y1 + h1 / 2;
        double r1Bottom = y1 - h1 / 2;

        // Rectangle 2 boundaries
        double r2Left = x2 - w2 / 2;
        double r2Right = x2 + w2 / 2;
        double r2Top = y2 + h2 / 2;
        double r2Bottom = y2 - h2 / 2;

        // Inside check
        if (r2Left >= r1Left && r2Right <= r1Right &&
            r2Top <= r1Top && r2Bottom >= r1Bottom) {

            System.out.println("Rectangle 2 is inside Rectangle 1");

        }
        // Overlap check
        else if (r2Right > r1Left && r2Left < r1Right &&
                 r2Top > r1Bottom && r2Bottom < r1Top) {

            System.out.println("Rectangle 2 overlaps Rectangle 1");

        }
        // No overlap
        else {
            System.out.println("Rectangle 2 does not overlap Rectangle 1");
        }
    }
}
