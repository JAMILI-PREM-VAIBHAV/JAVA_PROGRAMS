import java.io.*;
import java.util.*;
class Square{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.println("Enter n value: ");
        n=sc.nextInt();
        //The square of given number
        //System.out.println("The square of the given number is "+(n*n));
        //System.out.println("The square of the given number is "+(n*n*n));
        //The squares of numbers upto a given number
        for(int i=1;i<=n;i++){
            System.out.println("The squares of the numbers upto a given number is "+(i*i));
        }
        //The cubes of numbers upto a given number
        for(int i=1;i<=n;i++){
            System.out.println("The squares of the numbers upto a given number is "+(i*i*i));
        }
    }
}