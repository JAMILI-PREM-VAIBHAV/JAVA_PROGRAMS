/*//1.	Print numbers from 1 to N
import java.io.*;
import java.util.*;
class Printnumbers{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.println("Enter n value: ");
        n = sc.nextInt();
        for(int i=1;i<=n;i++){
            System.out.println(i);
        }
    }
}*/
//2.	Print numbers from N to 1
import java.io.*;
import java.util.*;
class Printnumbers{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.println("Enter n value: ");
        n = sc.nextInt();
        for(int i=n;i>=1;i--){
            System.out.println(i);
        }
    }
}
