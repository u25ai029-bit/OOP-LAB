import java.util.Scanner;

public class Demo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // ----- Cone -----
        System.out.println("Enter radius, height, slant height of Cone:");
        double r1 = sc.nextDouble();
        double h1 = sc.nextDouble();
        double s1 = sc.nextDouble();

        Cone c = new Cone(r1, h1, s1);
        c.calcArea();
        c.calcVol();
        c.DispArea();
        c.DispVol();

        // ----- Sphere -----
        System.out.println("\nEnter radius of Sphere:");
        double r2 = sc.nextDouble();

        Sphere sp = new Sphere(r2);
        sp.calcArea();
        sp.calcVol();
        sp.DispArea();
        sp.DispVol();

        // ----- Cylinder -----
        System.out.println("\nEnter radius and height of Cylinder:");
        double r3 = sc.nextDouble();
        double h3 = sc.nextDouble();

        Cylinder cy = new Cylinder(r3, h3);
        cy.calcArea();
        cy.calcVol();
        cy.DispArea();
        cy.DispVol();

        sc.close();
    }
}