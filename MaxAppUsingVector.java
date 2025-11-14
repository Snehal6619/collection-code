import java.util.*;
public class MaxAppUsingVector
{
           public static void main(String x[])
          {
                   Vector v=new Vector();
                   v.add(10);
                   v.add(20);
                   v.add(30);
                   v.add(40);
                   v.add(50);

                   int max=(int)v.get(0);
                  
                   for(Object obj : v)
                   {
                          if((int)obj>max)
                          {
                                max=(int)obj;
                          }
                   }
                  System.out.println("max value is="+max);
          }
}

/*int max=(int)v.get(0);
for(Object obj:v)
 {
         if((int)obj>max)
         {
                 max=(int)obj;
         }
 }*/