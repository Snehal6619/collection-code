import java.util.*;
public class CollectionMethod
{
       public static void main(String x[])
       {
               ArrayList al=new ArrayList();
               al.add(10);
               al.add(20);
               al.add(30);
               al.add(40);
               al.add(50);
        
               int size=al.size();      //size method
               System.out.println("Size of arraylist="+size);

               boolean b=al.isEmpty();    //isEmpty method
               if(b!=true)
                     System.out.println("collectoin are not empty");
               else
                     System.out.println("collection are empty");

              boolean b1=al.contains(20);   // contains method
              System.out.println("check 20 peasent in arraylist");
              if(b1)
                     System.out.println("element  prasent in arraylist");
              else
                      System.out.println("element are not prasent in arraylist");

               System.out.println("value print using iterator method");  // iterator method 
               Iterator i= al.iterator();
               while(i.hasNext())
               {
                       Object obj=i.next();
                       System.out.println(obj);
               }

               //object obj[]=al.toArray();  // toArray() method

                boolean b2=al.add(300);  // boolean add method
                if(b2)
                    System.out.println("Element are added");
                else
                      System.out.println("Element are not added");

                System.out.println("print element are added");
                Iterator i3=al.iterator();
                while(i3.hasNext())
                {
                          Object obj2=i3.next();
                          System.out.println(obj2);
                 }
 
                al.remove(3);      // remove method
                 System.out.println("print element after remove  ");
                Iterator i4=al.iterator();
                while(i4.hasNext())
                {
                          Object obj3=i4.next();
                          System.out.println(obj3);
                 }

       }
}