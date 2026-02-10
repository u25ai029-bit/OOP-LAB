class Cone extends Figure 
{

    double h, s;

    Cone(double r, double h, double s) 
    {
        this.r = r;
        this.h = h;
        this.s = s;
    }

    public void calcArea() 
    {
        a = (pi * r * s) + (pi * r * r);
    }

    public void calcVol() 
    {
        v = (pi * r * r * h) / 3;
    }

    public void DispArea() 
    {
        System.out.println("Cone Area = " + a);
    }

    public void DispVol() 
    {
        System.out.println("Cone Volume = " + v);
    }
}
