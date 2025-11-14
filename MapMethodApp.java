import java.util.*;
public class MapMethodApp
{
      public static void main(String x[])
        {
		LinkedHashMap<Integer,String>lm=new LinkedHashMap<Integer,String>();
		lm.put(1,"sai");
		lm.put(2,"ram");
		lm.put(3,"shyam");
		lm.put(4,"suresh");
		lm.put(5,"sumesh");

		String s=lm.get(4);
		System.out.println("Value="+s);

		Object obj=lm.get(2);
 		if(obj==null)
		     System.out.println("Key not prasent");
		else
			System.out.println("Key are prasent");

		System.out.println("Print keys");
		Set s1=lm.keySet();
  		for(Object obj1:s1)
		{
			System.out.println(obj1);
		}

		System.out.println("Print values");
		Collection c=lm.values();
		for(Object obj3:c)
		{
			System.out.println(obj3);
		}

  		System.out.println("remove value using index");
		lm.remove(5);
		Collection c2=lm.values();
	        for(Object obj5:c2)
		{
			System.out.println(obj5);	
		}

              /*Set<Map.Entry>  entrySet():
This method is used to  return a data map as an entry so we can get data using key and value pairs.*/

               System.out.println("Print key and values");
 		Set<Map.Entry<Integer,String>> m=lm.entrySet();

		for(Map.Entry<Integer,String> obj4:m)
		{
			System.out.println(obj4.getKey()+"\t"+obj4.getValue());
		}
	}
}