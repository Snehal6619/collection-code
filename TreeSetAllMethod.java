import java.util.*;
public class TreeSetAllMethod
{
           public static void main(String x[])
           {
                    TreeSet h=new TreeSet();
                    h.add(30);
                    h.add(50);
                    h.add(20);
                    h.add(10);
                    h.add(40);

                    System.out.println("Print element  using  default TreeSet() con");
                    System.out.println(h);
 
                                    
                    Vector h3=new Vector();                      
                    h3.add(2);
                    h3.add(4);
                    h3.add(3);
                    h3.add(1);
                    h3.add(5);
                   
                     TreeSet v=new  TreeSet(h3);

                    System.out.println("Print elemnt  using TreeSet (collection) con");
                    System.out.println(v);

           }
}