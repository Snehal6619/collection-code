//WAP to store 10 values in a vector and find second max without using sorting?
import java.util.*;
public class VectorSecondMax{
public static void main(String x[])
{
  Vector v=new Vector();
  v.add(10);
  v.add(20);
  v.add(30);
  v.add(40);
  v.add(50);
  v.add(60);
  int max=(int)v.get(0);
  int smax=(int)v.get(0);
  for(Object obj:v)
 {
   if((int) obj>max)
   {
	max=(int)obj;
   }
 }
System.out.println(max);
  for(Object obj:v)
 {
   if((int) obj>smax  && (int)obj<max)
   {
	smax=(int)obj;
   }
 }
System.out.println(smax);

}
}
