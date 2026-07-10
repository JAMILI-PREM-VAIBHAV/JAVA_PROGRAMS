import java.io.*;
import java.util.*;
class Arithmetic{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        //int a,b;
        //System.out.println("Enter a valiue: ");
        //a = sc.nextInt();
        //System.out.println("Enter b value: ");
        //b=sc.nextInt();
        add a = new add();
        sub s = new sub();
        mul m = new mul();
        div d = new div();
        a.addition(10,20);
        s.subtraction(10,20);
        m.multiplication(10,20);
        d.division(20,10);
    }
}
class add{
    void addition(int a, int b){
        System.out.println("The addition between a and b is "+(a+b));
    }
}
class sub{
    void subtraction(int a, int b){
        System.out.println("The subtraction between a and b is "+(a-b));
    }
}
class mul{
    void multiplication(int a, int b){
        System.out.println("the multiplication between a and b is "+(a*b));
    }
}
class div{
    void division(int a, int b){
        System.out.println("The division between a and b is  "+(a/b));
    }
}