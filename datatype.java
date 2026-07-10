import java.io.*;
import java.util.*;
class datatype
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter integer value");
        int a=sc.nextInt();
        System.out.println("int="+a);
        System.out.println("enter float value");
        float b=sc.nextFloat();
        System.out.println("float="+b);
        System.out.println("enter char value");
        char c=sc.next().charAt(0);
        System.out.println("char="+c);
        System.out.println("enter string value");
        String d=sc.nextLine();
        System.out.println(d);
        System.out.println("enter double value");
        double e=sc.nextDouble();
        System.out.println("double="+e);
    }
}