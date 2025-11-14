import java.util.*;
public class PractCollectionMeth
{
	public static void main(String x[])
	{
		Vector v = new Vector();
		v.add(10);
		v.add(20);
		v.add(30);
		v.add(40);
		v.add(50);
	
		int size=v.size();
		System.out.println("Size of arrayList =>"+size);

		boolean b=v.isEmpty();
		if(b)
			System.out.println("Collection is not empty");
		else
			System.out.println("Collection is  empty");

		boolean b1=v.contains(30);
		if(b1)
			System.out.println("Element prasent in collection");
		else 
			System.out.println("Element not prasent in collection");

		Object obj[]=v.toArray();
		for(int i=0;i<obj.length;i++)
		{
			System.out.println(obj[i]);
		}

		ArrayList a=new ArrayList();
		a.add(30);
		a.add(50);
		boolean b2=v.containsAll(a);
		if(b2)
			System.out.println("Prasent");
		else
			System.out.println("not prasent");

		LinkedList l=new LinkedList();
		l.add(40);
		l.add(60);
		boolean b3=v.addAll(l);
		if(b3)
			System.out.println("Element are added");
		else
			System.out.println("Element not added");
		System.out.println(l);
	}
}