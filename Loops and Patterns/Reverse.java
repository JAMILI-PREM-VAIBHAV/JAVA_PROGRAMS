//6.	Reverse a number
import java.io.*;
import java.util.*;
class Reverse{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int num,res=0;
        System.out.println("Enter num value");
        num = sc.nextInt();
        while(num!=0){
            res=res*10+(num%10);
            num=num/10;
        }
        System.out.print(res);
    }
}