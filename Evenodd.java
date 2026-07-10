//7.	Check if a number is even or odd
import java.io.*;
import java.util.*;
class Evenodd{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n;
        n = sc.nextInt();
        System.out.println(n);
        if(n%2==0){
            System.out.println("the given number is even");
        }
        else{
            System.out.println("the given number is odd");
        }
    }
}