import java.util.*;
public class GenApp
{
     public static void main(String x[])
     {
            ArrayList <Integer> al=new ArrayList<Integer>();
            al.add(10);
            al.add(20);
            al.add(30);
            al.add(40);
            al.add(50);
      	    int sum=0;
		for(Integer i:al)
		{
                      sum=sum+i;
		}
		System.out.println("Sum ="+sum);
      }
}