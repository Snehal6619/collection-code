import java.util,*;
class A()
{
      int a[];
      A(int a[])
      {
            this.a=a;
      }
     void display()
     {
           System.out.println("Array element");
           for(int i=0;i<a.length;i++)
           {
                 System.out.println(a[i]);
           }
     }
}
public class ConApp
{
     public static void main(String x[])
      {
             Scanner sa = new Scanner(System.in);
             int a[]=new int[5];
             System.out.println("Enetr array element");
             for(int i=0;i<a.length;i++)
              {
                   a[i]=sc.nextInt();
              }
                A a1=new A(a);
               a1.display();
      }
  }
