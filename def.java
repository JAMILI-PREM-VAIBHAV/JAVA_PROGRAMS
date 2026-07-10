import java.io.*;
import java.util.*;
class buffer
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        StringBuffer s1=new StringBuffer("prem");
        System.out.println("string is"+s1);
        s1.delete(0,2);
        System.out.println("after deleted our string is"+s1);
    }
}