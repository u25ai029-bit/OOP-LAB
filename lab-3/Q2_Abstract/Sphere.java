
class Sphere extends Figure 
{

    Sphere(double r) 
    {
        this.r = r;
    }

    public void calcArea() 
    {
        a = 4 * pi * r * r;
    }

    public void calcVol() 
     {
        v = (4 * pi * r * r * r) / 3;
    }

    public void DispArea() {
        System.out.println("Sphere Area = " + a);
    }

    public void DispVol() 
    {
        System.out.println("Sphere Volume = " + v);
    }
}
