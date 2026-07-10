//5.	Find the largest/smallest of three numbers
import java.io.*;
import java.util.*;
class Largest{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int a,b,c;
        a = sc.nextInt();
        b=sc.nextInt();
        c=sc.nextInt();
        if(a>b && a>c){
            System.out.println("The largest num is "+a);
        }
        else if(b>c){
            System.out.println("The largest num is "+b);
        }
        else{
            System.out.println("The largest num is "+c);
        }
    }
}