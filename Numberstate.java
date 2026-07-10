//6.	Check if a number is positive, negative, or zero
import java.io.*;
import java.util.*;
class Numberstate{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n;
        n = sc.nextInt();
        System.out.println(n);
        if(n==0){
            System.out.println("the given number is zero");
        }
        else if(n>0){
            System.out.println("The given number is +ve");
        }
        else{
            System.out.println("The given number is -ve");
        }
    }
}