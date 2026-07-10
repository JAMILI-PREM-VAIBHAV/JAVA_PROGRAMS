import java.io.*;
import java.util.*;
abstract class shape
{
    abstract void area();
}
class rect extends shape
{
    int l,b;
    rect(int x,int y)
    {
        l=x;
        b=y;
    }
    public void area()
    {
        System.out.println("rect="+l*b);
    }
}
class circle extends shape
{
    double r;
    circle(double v)
    {
        r=v;
    }
     void area()
    {
        System.out.println("circle="+3.14*r*r);
    }
}
class abs
{
    public static void main(String args[])
    {
    rect a1=new rect(10,2);
    a1.area();
    circle c1=new circle(1.0);
    c1.area();
}
}