//WAP to store  10 values in Vector and find the occurrence of every element?
import java.util.*;
public class VectorOccuranceOfEle{
public static void main(String x[])
{
  Vector v=new Vector();
  v.add(10);
  v.add(20);
  v.add(30);
  v.add(40);
  v.add(50);
  v.add(60);
  v.add(20);
  v.add(30);
  v.add(40);
  v.add(50);
  v.add(60);
  for(Object obj:v)
 {  int cnt=0;
    for(Object ele:v)
   {
	if((int)obj==(int)ele)
	{
	cnt++;
	}
   }
  System.out.println("Frequency of "+(int) obj+" is =" +cnt);
 }
}
}
