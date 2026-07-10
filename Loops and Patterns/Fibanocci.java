//Fibonacci series up to N terms
import java.io.*;
import java.util.*;
class Fibanocci{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n,sum=0;
        int a=0,b=1;
        System.out.println("Enter n value: ");
        n = sc.nextInt();
        for(int i=1;i<=n;i++){
            System.out.println(a);
            sum=a+b;
            a=b;
            b=sum;
        }
    }
}