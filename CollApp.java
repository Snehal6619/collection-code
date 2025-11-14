import java.util.*;
public class CollApp
{
	public static void main(String x[])
	{
		ArrayList al=new ArrayList();
		al.add(10);
		al.add(20);
		
		Iterator i=al.iterator();
		while(i.hasNext())
		{
			Object obj=i.next();
			System.out.println(obj);
		}
		al.remove(1);
		System.out.println("Value print after remove() use");
		Iterator i1=al.iterator();
		while(i1.hasNext())
		{
			Object obj2=i1.next();
			System.out.println(obj2);
		}
	}
}