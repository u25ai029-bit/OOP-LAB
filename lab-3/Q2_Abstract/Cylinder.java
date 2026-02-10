class Cylinder extends Figure 
{

    double h;

    Cylinder(double r, double h) 
    {
        this.r = r;
        this.h = h;
    }

    @Override
    public void calcArea() 
    {
        a = (2 * pi * r * r) + (2 * pi * r * h);
    }

    public void calcVol() 
    {
        v = pi * r * r * h;
    }

    public void DispArea() 
    {
        System.out.println("Cylinder Area = " + a);
    }

    public void DispVol() 
    {
        System.out.println("Cylinder Volume = " + v);
    }
}

