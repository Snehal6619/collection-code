import java.util.*;
public class AppCol
{
       public static void main(String x[])
       {
             ArrayList al=new ArrayList();
             al.add(10);
             al.add(20);
             al.add(30);
             al.add(40);
             al.add(20);
             al.add(10);
             al.add(50);
             al.add(60);
             al.add(10);
             System.out.println("print value"+al);
             int ind=al.indexOf(50);
             if(ind!=1)
                 System.out.println("element search at index="+ind);
              else
                 System.out.println("elment not search");
       }
}