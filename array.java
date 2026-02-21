import java.io.*;
import java.util.*;
class array
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int sum=0,avg=0;
        System.out.println("enter array size");
        int n=sc.nextInt();
        int a[]=new int[n];
        System.out.println("enter array elements");
        int i;
        for(i=0;i<n;i++)
        {
            a[i]=sc.nextInt();
        }
        System.out.println("array elements are");
        for(i=0;i<n;i++)
        {
            System.out.println(a[i]);
        }
        for(i=0;i<n;i++)
        {
            sum=sum+a[i];
            avg=sum/n;
        }
        System.out.println("sum="+sum);
        System.out.println("avg="+avg);
    }
}  
