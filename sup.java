import java.io.*;
import java.util.*;
class a
{
    void display()
    {
        System.out.println("A's method");
    }
}
class b extends a
{
    void display()
    {
        super.display();
        System.out.println("b's method");
    }
}
class sup
{
    public static void main(String args[])
    {
        b b1=new b();
        b1.display();
    }
}
