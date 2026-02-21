 import java.io.*;
 import java.util.*;
 class user
 {
    public static void main(String args[])
    {
        try
        {
            throw new MyException(20);
        }
        catch(MyException e)
        {
            System.out.println(e.toString());
        }
    }
 }
 class MyException extends Exception 
 {
    int a;
    MyException(int b)
    {
        a=b;
    }
    public String toString()
    {
        return("exception number="+a);
    }
 }