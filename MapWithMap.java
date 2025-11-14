import java.util.*;
public class MapWithMap
{
	public static void main(String x[])
	{
		LinkedHashMap<String ,LinkedHashMap<Integer,String>> map=new LinkedHashMap<>();
		
		LinkedHashMap <Integer,String>l=new LinkedHashMap();
		l.put(1,"Ram");
		l.put(2,"Shyam");
		l.put(3,"Ganesh");

		LinkedHashMap <Integer,String>l1=new LinkedHashMap();
		l1.put(1,"Dinesh");
		l1.put(2,"Ghanshyam");
		l1.put(3,"Rajesh");

		map.put("FE",l);
		map.put("SE",l1);

		Set<Map.Entry<String , LinkedHashMap<Integer,String>>>s=map.entrySet();
		for(Map.Entry<String,LinkedHashMap <Integer,String>>obj:s)
		{
			String key=obj.getKey();
			System.out.println("Student list of"+key);

			 LinkedHashMap<Integer,String> v1=obj.getValue();

			Set<Map.Entry<Integer,String>>v=v1.entrySet();
			for(Map.Entry<Integer,String>obj1:v)
			{
				Integer id=obj1.getKey();
				System.out.println(id);

				String value=obj1.getValue();
				System.out.println(value);
			}
			System.out.println("\n");
		}
	}
}