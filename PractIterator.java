import java.util.*;
public class PractIterator
{
	public static void main(String x[])
	{	
		ArrayList al=new ArrayList();
		al.add(10);
		al.add(20);
		al.add(30);
		al.add(40);
		al.add(50);
		
		System.out.println("Print element usint iterator method:");
		Iterator i=al.iterator();
		while(i.hasNext())
		{
			Object obj=i.next();
			System.out.println(obj);
		}
		
		al.remove(3);
		System.out.println("Remove element= "+al);
	}
}