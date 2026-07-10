//4.	Swap two numbers (with/without a temporary variable)
import java.io.*;
import java.util.*;
class Temporary{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int a,b,temp;
        a = sc.nextInt();
        b=sc.nextInt();
        System.out.println("a value before swapping "+a);
        System.out.println("b value before swapping "+b);
        //with using temporary variable
        //temp=a;
        //a=b;
        //b=temp;
        //without using temporary variable
        //a=10;
        //b=20;
        //output
        //a=20;
        //b=10;
        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println("a value after swapping "+a);
        System.out.println("a value after swapping "+b);
    }
}