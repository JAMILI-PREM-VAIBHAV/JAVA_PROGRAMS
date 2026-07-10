import java.io.*;
import java.util.*;
class s
{
    int a;
}
class r extends s
{
    int b;
}
class v extends r
{
    int c;
    void display()
    {
        System.out.println(a+" "+b+" "+c);
    }    
}
class si
{
    public static void main(String args[])
    {
        v v1=new v();
        v1.a=10;
        v1.b=20;
        v1.c=50;
        v1.display();
    }
}