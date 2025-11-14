import java.util.*;
public class PractMapMethod
{
        public static void main(String x[])
     	{
		LinkedHashMap <Integer,String>l=new LinkedHashMap<>();
   		l.put(1,"A");
   		l.put(2,"B");
   		l.put(3,"C");
   		l.put(4,"D");
   		l.put(5,"E");

		//jr aaplyala key lagat asel tr
		System.out.println("Print key");
		Set key=l.keySet();
		for(Object obj2 :key)
		{
			System.out.println(obj2);
		}
	     //jr aaplyala value lagat asel tr
		System.out.println("Print values");
		Collection c=l.values();
		for(Object obj1:c)
		{
			System.out.println(obj1);
		}
		
		//jr aaplyala key ani value lagat asel tr
		System.out.println("Print key and value");
		Set<Map.Entry<Integer,String>>obj=l.entrySet();
		for(Map.Entry<Integer,String>m:obj)
		{
			Integer i=m.getKey();
			String s=m.getValue();
			System.out.println(i+"\t"+s);
		}
		
	}
}