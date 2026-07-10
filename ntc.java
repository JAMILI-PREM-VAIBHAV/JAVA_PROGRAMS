import java.io.*;
import java.util.*;
class ntc
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int a,b,c;
        int d[]={1,2,3};
        String s1=" vaibhav";
        a=sc.nextInt();
        b=sc.nextInt();
        try
        {
            c=a/b;
            try
            {
                d[3]=4;
                try
                {
                    s1.charAt(7);
                }
                catch(StringIndexOutOfBoundsException sioobe)
                {
                     System.out.println(sioobe);
                }
            }
                catch(ArrayIndexOutOfBoundsException aioobe)
                {
                     System.out.println(aioobe);
                }
        }
        catch(ArithmeticException ae)
        {
           System.out.println(ae); 
        }
    }
}                
        