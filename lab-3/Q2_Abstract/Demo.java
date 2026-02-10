
public class Demo 
{
    public static void main(String[] args)
    {
        Cone c = new Cone(5,10,12);
        Sphere sp = new Sphere(7);
        Cylinder cy = new Cylinder(4,8);

        c.calcArea();
        c.calcVol();
        c.DispArea();
        c.DispVol();

        sp.calcArea();
        sp.calcVol();
        sp.DispArea();
        sp.DispVol();

        cy.calcArea();
        cy.calcVol();
        cy.DispArea();
        cy.DispVol();
    }
}
