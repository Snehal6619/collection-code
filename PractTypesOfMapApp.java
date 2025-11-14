import java.util.*;
public class PractTypesOfMapApp
{
        public static void main(String x[])
     	{
		LinkedHashMap<Integer,String>l=new LinkedHashMap<>();
   		l.put(3,"A");
   		l.put(4,"B");
   		l.put(2,"C");
   		l.put(5,"D");
   		l.put(1,"E");
		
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