import java.util.*;
public class IteratorMethod
{
       public static void main(String x[])
       {
                 ArrayList al=new ArrayList();
                 al.add(10);
                  al.add(20);
                 al.add(30);
                 al.add(40);
                 al.add(50);
       
                 System.out.println("value print using iterator()");
                 Iterator i=al.iterator();
                 while(i.hasNext())
                 {
                          Object obj=i.next();
                           System.out.println(obj);
                 }
                al.remove(3);
                System.out.println("value print after remove() use");
                 Iterator i1=al.iterator();
                 while(i1.hasNext())
                 {
                          Object obj1=i1.next();
                           System.out.println(obj1);
                 }
       }
}

/*import java.util.*;
public class ItApp
{
       public static void main(String x[])
      {
               ArrayList al=new ArrayList();
               al.add(10);
               al.add(20);
               al.add(30);
               al.add(40);
               al.add(50);
 
               System.out.println("print ArrayList element ");
               Iterator i=al.iterator();
               while(i.hasNext())
               {
                         Object obj=i.next();
                          System.out.println("obj");
               }
              al.remove(4);
              System.out.println("Remove after element"+al);
      }
}*/