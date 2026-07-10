import java.io.*;
import java.util.*;
class reverse
{
  public static void main(String args[])
  {
	 Scanner sc=new Scanner(System.in);
	 System.out.println("enter the value of n");
    int n=sc.nextInt();
	 int rev=0,r;
	 while(n!=0)
	 {
	   r=n%10;
		rev=rev*10+r;
		n=n/10;
	 }
	 System.out.println("rev="+rev);
  }
} 