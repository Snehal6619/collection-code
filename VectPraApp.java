import java.util.*;
public class VectPraApp
{
	public static void main(String x[])
	{
		ArrayList al=new ArrayList();
		al.add(10);
		al.add(20);
		al.add(30);
		al.add(40);
		
		System.out.println("Print array element");
		
		Iterator i=al.iterator();
		while(i.hasNext())   
		{
			Object obj=i.next();
			System.out.println(obj);
		}

		System.out.println("Remove array element");
		al.remove(3);
		Iterator i1=al.iterator();
		while(i1.hasNext())   
		{
			Object obj1=i1.next();
			System.out.println(obj1);
		}
	}
}