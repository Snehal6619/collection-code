import java.util.*;
public class AppColle
{
	public static void main(String x[])
	{
		Vector v=new Vector();
		v.add(10);
		v.add(20);
		v.add(30);
		v.add(40);
		v.add(50);

		/*iterator methods
		Iterator i=v.iterator();
		while(i.hasNext())
		{
			Object obj=i.next();
			System.out.println(obj);
		}
		v.remove(2);
		System.out.println(v);*/

		v.add(5,60);
		System.out.println(v);

		v.set(1,100);
		System.out.println(v);

		Object obj=v.get(3);
		System.out.println(obj);
	
		boolean b=v.contains(40);
		if(b)
			System.out.println("Element are prasent ");
		else
			System.out.println("Element not prasent");
		
	}
}
