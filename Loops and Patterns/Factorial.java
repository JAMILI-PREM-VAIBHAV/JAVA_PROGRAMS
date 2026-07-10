//4.	Factorial of a number
import java.io.*;
import java.util.*;
class Factorial{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n,fact=1;
        System.out.println("Enter n value: ");
        n = sc.nextInt();
        for(int i=n;i>=1;i--){
            fact=fact*i;
        }
        System.out.println("The factorial of a given number is "+fact);
    }
}