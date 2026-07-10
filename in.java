import java.io.*;
import java.util.*;
interface inter1
{
    abstract void show();
}
interface inter2
{
    abstract void display();
}
class a implements inter1,inter2
{
    public void display()
    {
        System.out.println("b's method");
    }
    public void show()
    {
        System.out.println("interface method");
    }
}
class in
{
    public static void main(String args[])
    {
        a a1=new a();
        a1.display();
        a1.show();
    }
}