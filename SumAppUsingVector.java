import java.util.*;
public class SumAppUsingVector
{
        public static void main(String x[])
        {
                Vector v=new Vector();
                v.add(10);
                v.add(20);
                v.add(30);
                v.add(40);
                v.add(50);

               int sum=0;
            
               for(Object obj : v)
               {
                     sum=sum+(int)obj;
               }
               System.out.println("sum is="+sum);
        }
}