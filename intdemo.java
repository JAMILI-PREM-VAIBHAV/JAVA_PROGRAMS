import java.io.*;
interface int1{
    void dis();
  static  void print(){
        System.out.println("static method");
    }
}
class a implements int1{
   public  void dis(){
         System.out.println("abb method");
    }
}
class main{
    public static void main(String args[]){
        int1 i;
        i=new a();
        i.dis();
        int1.print();
        
    }
}
    