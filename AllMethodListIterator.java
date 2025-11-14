import java.util.*;
public class AllMethodListIterator
{
        public static void main(String x[])
        {
                 Vector v= new Vector();
                  v.add(10);
                  v.add(20);
                  v.add(30);
                  v.add(40);
                  v.add(50);

                   System.out.println("Element  vector using ListIterator");
               
                    ListIterator li= v.listIterator();
                     while(li.hasNext())
                     {
                             Object obj=li.next();
                              System.out.println(obj);
                     }

                   System.out.println("element in backword direction");
                   ListIterator li1 =v.listIterator(v.size());
                   while(li1.hasPrevious())
                   {
                             Object obj=li1.previous();
                              System.out.println(obj);
                   }			
         }
}