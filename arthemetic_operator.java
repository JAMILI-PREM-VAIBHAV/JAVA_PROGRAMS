class add
{
    void addition()
    {
       int a=20,b=10;
       System.out.println("add="+(a+b));   
    }
}
class sub
{
    void subtraction()
    {
        int a=30,b=20;
        System.out.println("sub="+(a-b));
    }
}
class mul
{
    void multiplication()
    {
        int a=20,b=10;
        System.out.println("mul="+(a*b));
    }
}
class div
{
    void division()
    {
        int a=20,b=10;
        System.out.println("div="+(a/b));
    }
}
class mod
{
    void modulo()
    {
        int a=20,b=10;
        System.out.println("mod="+(a%b));
    }
    
}
import java.io.*;
class arthemetic_operator
{
    public static void main(String args[])
    {
        add a1=new add();
        a1.addition();
        sub a2=new sub(); 
        a2.subtraction();
        mul a3=new mul();
        a3.multiplication();
        div a4=new div();
        a4.division();
        mod a5=new mod();
        a5.modulo();
    }
}