//3.	Sum of first N natural numbers
import java.io.*;
import java.util.*;
class Sumnatural{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n,sum=0;
        System.out.println("Enter n value: ");
        n = sc.nextInt();
        for(int i=1;i<=n;i++){
            sum=sum+i;
        }
        System.out.println("The sum of given n natural no's is "+sum);
    }
}