import java.io.*;
import java.util.*;
class ehm
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int a,b,c;
        int d[]={1,2,3};
        String s1=" vaibhav";
        try
        {
            d[4]=4;
            s1.charAt(7);
            a=sc.nextInt();
            b=sc.nextInt();
            c=a/b;
            System.out.println("c="+c);
        }
        catch(ArithmeticException ae)
        {
           System.out.println(ae); 
        }
        catch(StringIndexOutOfBoundsException sioobe)
        {
            System.out.println(sioobe);
        }
        catch(ArrayIndexOutOfBoundsException aioobe)
        {
            System.out.println(aioobe);
        }
    }
}