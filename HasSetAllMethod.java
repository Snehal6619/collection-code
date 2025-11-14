import java.util.*;
public class HasSetAllMethod
{
           public static void main(String x[])
           {
                    HashSet h=new HashSet();
                    h.add(10);
                    h.add(20);
                    h.add(30);
                    h.add(40);
                    h.add(50);

                    System.out.println("Print elemnt  using hash set() con");
                    System.out.println(h);
 
                      HashSet h1=new HashSet(5);
                    h1.add(10);
                    h1.add(20);
                    h1.add(30);
                    h1.add(40);
                    h1.add(50);

                    System.out.println("Print elemnt  using hash set(initial value) con");
                    System.out.println(h1);

                    HashSet h2=new HashSet(5,1);
                    h2.add(10);
                    h2.add(20);
                    h2.add(30);
                    h2.add(40);
                    h2.add(50);

                    System.out.println("Print elemnt  using hash set(initial cpacit,incremental capacity) con");
                    System.out.println(h2);

             
           }
}