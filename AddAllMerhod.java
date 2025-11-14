import java.util.*;
public class AddAllMerhod
{
      public static void main(String x[])
     {
              ArrayList al=new ArrayList();
              al.add(10);
              al.add(20);
              al.add(30);
              al.add(40);
              al.add(50);
 
              System.out.println("Array list befor adding element"+al);
               ArrayList v=new ArrayList();
               v.add(60);
               v.add(70);
               boolean b=al.addAll(v);
               if(b==true)
                      System.out.println("Add element"+al);
              else
                      System.out.println("Element are not add");

            
     }
}