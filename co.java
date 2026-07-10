import java.io.*;
import java.util.*;
class s
{
    int a;
}
class v extends s
{
    int b;
    void display()
    {
        System.out.println("a+b="+a+b);
    }    
}
class si
{
    public static void main(String args[])
    {
        v v1=new v();
        v1.a=10;
        v1.b=20;
        v1.dislay();
    }
}